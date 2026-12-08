# SPDX-License-Identifier: MIT
"""Build content/glossary.json from glossary_data.G and link each term to the lesson
where it is taught, by searching the lesson files that exist under content/u*/.

Re-run any time (e.g. after units 6–8 are written):
    python3 link_glossary.py            # writes glossary.json and prints a link report
Match priority (first hit wins, lessons in book order):
  1. a `definition` block whose term matches            -> lesson, block page, definition text
  2. a heading (level 2/3) that contains the term         -> lesson, heading page
  3. the lesson title / keyTerms contain the term          -> lesson, page of first block mentioning it
  4. MANUAL overrides below (term -> lesson id, optional search phrase)
Unlinked terms keep the page of the glossary list (213–217).
"""
import glob, json, os, re, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from glossary_data import G

SRC = os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))), 'src')
OUT = os.path.join(SRC, 'content', 'glossary.json')

# Alternative Arabic phrasings used in the lessons (term -> list of search phrases).
ALIASES = {
    "المدارات المحرمة": ["مدار محرم", "المدارات المحرمة"],
    "سلسلة ليمان": ["ليمان"], "سلسلة باشن": ["باشن"], "سلسلة بفوند": ["بفوند"], "سلسلة براكيت": ["براكيت"],
    "كمات": ["الكمات", "كمات", "كمّات"],
    "مصادر ضوئية": ["المصادر الضوئية"],
    "دائرة مهتزة": ["الدائرة المهتزة"],
    "العدد الكمي الرئيس": ["العدد الكمي الرئيسي", "العدد الكمي الرئيس"],
    "جرس إنذار": ["جرس", "الإنذار"],
    "معامل التكبير": ["معامل تكبير", "معامل التكبير"],
    "دائرة هوائي": ["دائرة الهوائي"],
    "الطيف الذري": ["طيف العناصر", "الطيف"],
    "موجات مسموعة": ["مسموعة", "الموجات الصوتية"],
    "طيف الأشعة السينية المميزة": ["المميز", "المميزة"],
    "طيف الأشعة السينية المتصل": ["المتصل", "الطيف المتصل"],
    "أضواء ملونة": ["الأضواء الملونة"],
    "ضوء وحيد اللون": ["وحيد اللون"],
    "شدة الإضاءة": ["شدة الضوء", "شدة الإضاءة"],
    "سطح معدني": ["سطح فلزي", "سطح المعدن"],
    "دائرة الميكرفون": ["الميكروفون", "الميكرفون"],
    "الطاقة الإشعاعية": ["الطاقة الإشعاعية"],
    "تأين الغازات": ["تأين", "التأين"],
    "إلكترون فولت (أ.ف)": ["الإلكترون فولت", "إلكترون فولت"],
    "مولد التيار الكهربائي": ["مولد التيار المتردد", "الدينامو"],
    "ليزر الياقوت": ["ليزر الياقوت", "الياقوت"],
    "آنود (المصعد)": ["الآنود", "آنود", "المصعد"],
    "كاثود (المهبط)": ["الكاثود", "كاثود", "المهبط"],
    "العزم (كمية التحرك)": ["كمية التحرك"],
    "كاشف الذبذبات (اسيلوسكوب)": ["كاشف الذبذبات", "الاسيلوسكوب"],
    "بلورة سالبة (مانحة)": ["البلورة السالبة", "النوع السالب", "بلورة سالبة"],
    "بلورة من النوع الموجب (بلورة مستقبلة)": ["البلورة الموجبة", "النوع الموجب", "بلورة موجبة"],
    "الوصلة الثنائية من نوع (P-N)": ["الوصلة الثنائية"],
    "دائرة الرنين (التوليف)": ["دائرة الرنين"],
    "نظرية الكم القديمة (التقليدية)": ["نظرية الكم القديمة", "النظرية الكمية القديمة"],
    "ضخ ضوئي (كشاف ضوئي)": ["الضخ الضوئي", "ضخ ضوئي"],
    "مفتاح عاكس (مزدوج)": ["مفتاح عاكس", "المفتاح العاكس"],
    "مجرة المرأة المسلسلة": ["مجرة المرأة المقيدة بالسلاسل", "المرأة المسلسلة"],
    "المجرة الحلزونية": ["المجرات الحلزونية"],
    "مجرة": ["المجرة", "المجرات"],
    "الكون الممتد": ["الكون الممتد"],
    "التصادم في بعدين": ["التصادم في بُعدين", "التصادم في بعدين"],
    "صواريخ ذاتية الدفع": ["الصواريخ ذاتية الدفع"],
    "سرعة الإفلات": ["سرعة الإفلات"],
    "الأميتر الحراري": ["الأميتر الحراري"],
    "كشاف جيجر": ["عداد جيجر", "كشاف جيجر", "جيجر"],
    "طيف ذرة الهيدروجين": ["طيف ذرة الهيدروجين", "طيف الهيدروجين"],
    "حياة النجوم": ["تطور النجوم", "حياة النجوم"],
    "الفيزياء الكونية": [],
    "النجم الساطع": ["النجم الساطع"],
    "مستوى طاقة مستقر": ["شبه المستقر", "مستوى طاقة مستقر", "المستوى شبه المستقر"],
    "استيطان عكسي": ["الاستيطان العكسي", "استيطان عكسي", "التوزيع العكسي"],
    "التوصيل الأمامي": ["التوصيل الأمامي", "الانحياز الأمامي"],
    "الملفات الحارفة": ["الملفات الحارفة"],
    "بندقية الإلكترونات": ["بندقية الإلكترونات", "مدفع الإلكترونات", "المدفع الإلكتروني"],
    "أنبوبة أشعة الكاثود": ["أنبوبة أشعة الكاثود"],
    "التيار المعدل": ["التيار المعدل", "تعديل التيار"],
    "طاقة الربط النووي": ["طاقة الربط النووية", "طاقة الربط النووي"],
    "العدد الكتلي النووي": ["العدد الكتلي"],
    "الطاقة غير المتجددة": ["الطاقة غير المتجددة", "غير المتجددة"],
    "طاقة متجددة": ["الطاقة المتجددة", "متجددة"],
    "طاقة الكتلة الحيوية": ["الكتلة الحيوية"],
    "الإشعاع المنتشر": ["الإشعاع المنتشر", "الإشعاع غير المباشر"],
    "الخلايا الكهروضوئية": ["الخلية الكهروضوئية", "الخلايا الكهروضوئية"],
    "إلكترون ضوئي": ["الإلكترونات الضوئية", "إلكترون ضوئي", "الإلكترون الضوئي"],
    "باعث إلكترونات ضوئية": ["باعث", "المهبط"],
    "أشباه الموصلات": ["أشباه الموصلات"],
    "أشباه موصلات نقية": ["أشباه الموصلات النقية"],
    "أشباه الموصلات غير النقية": ["أشباه الموصلات غير النقية"],
    "الفجوة الموجبة": ["الفجوة الموجبة", "الفجوات الموجبة", "الفجوة"],
    "الجهد الحاجز": ["الجهد الحاجز", "حاجز الجهد"],
    "دائرة متكاملة": ["الدوائر المتكاملة", "الدائرة المتكاملة"],
    "تكميم بلانك للطاقة": ["تكميم الطاقة", "مبدأ بلانك"],
    "سلاسل الطيف": ["سلاسل الطيف", "السلاسل الطيفية"],
    "الأطياف الخطية": ["الطيف الخطي", "الأطياف الخطية"],
    "التحلل الإشعاعي": ["التحلل الإشعاعي", "التحليل الإشعاعي"],
}

# Manual decisions when automatic search is ambiguous or misses:
#   term -> lesson id | (lesson id, page) | None (force unlinked: generic word, or only mentioned in passing)
# A lesson id that does not exist (yet) is ignored, so the term stays unlinked.
MANUAL = {
    "مجرة": "u9l3",
    "الكون": "u9l1",
    "الفيزياء الكونية": None,          # the unit title, not a lesson term
    "الفيزياء النووية": None,          # unit title
    "الأجهزة الإلكترونية": None,       # unit title
    "حياة النجوم": ("u9l4", 208),
    "مجرة المرأة المسلسلة": "u9l3",
    "التصادم في بعدين": "u1l2",
    "كاثود (المهبط)": "u4l1",
    "باعث إلكترونات ضوئية": "u6l2",
    "مولد التيار الكهربائي": "u2l2",
    "بندقية الإلكترونات": "u4l2",
    "إلكترون فولت (أ.ف)": "u5l6",
    "المدارات المحرمة": "u5l7",
    "تأين الغازات": "u4l1",
    "سلسلة ليمان": "u5l8",
    "سلسلة باشن": "u5l8",
    "سلسلة بفوند": "u5l8",
    "سلسلة براكيت": "u5l8",
    "سلاسل الطيف": "u5l3",
    "نظرية الكم": "u6l4",
    "كمات": "u5l6",
    "نظرية الكم القديمة (التقليدية)": "u5l7",
    "مصادر ضوئية": "u5l2",
    "دائرة مهتزة": "u2l10",
    "العدد الكمي الرئيس": "u5l7",
    "ليزر الياقوت": "u6l8",
    "جرس إنذار": "u6l5",
    "معامل التكبير": "u3l6",
    "دائرة هوائي": "u4l5",
    "الطيف الذري": "u5l2",
    "قاعدة": ("u3l5", 73),
    "الباعث": ("u3l5", 73),
    "إثارة ضوئية": ("u6l8", 170),
    "ضخ ضوئي (كشاف ضوئي)": ("u6l8", 170),
    "موجات مسموعة": "u4l5",
    "طيف الأشعة السينية المميزة": "u6l6",
    "طيف الأشعة السينية المتصل": "u6l6",
    "أضواء ملونة": "u4l9",
    "ضوء وحيد اللون": "u6l7",
    "شدة الإضاءة": "u6l3",
    "سطح معدني": "u6l1",
    "دائرة الميكرفون": "u4l5",
    "الطاقة الإشعاعية": "u5l6",
    # generic words / only mentioned in passing -> unlinked
    "انبعاث": None, "إشعاع": None, "الطول الموجي": None, "مواد موصلة": None,
    "رديء التوصيل": None, "جزيء": None, "ميكانيكا الكم": None, "مفتاح عاكس (مزدوج)": None,
}

TASHKEEL = re.compile(r'[ؐ-ًؚ-ٰٟۖ-ۭـ]')


def norm(s):
    s = TASHKEEL.sub('', s)
    s = re.sub('[أإآ]', 'ا', s)
    s = s.replace('ى', 'ي').replace('ة', 'ه')
    s = re.sub(r'[*=$«»()\[\]:،,.]', ' ', s)
    return re.sub(r'\s+', ' ', s).strip()


def strip_paren(t):
    return re.sub(r'\s*\(.*?\)\s*', ' ', t).strip()


def phrases(term):
    out = list(ALIASES.get(term, []))
    base = strip_paren(term)
    for p in (term, base):
        if p and p not in out:
            out.append(p)
    return [norm(p) for p in out if p]


def lesson_files():
    files = []
    for f in glob.glob(os.path.join(SRC, 'content', 'u*', 'l*.json')):
        m = re.search(r'/u(\d+)/l(\d+)\.json$', f)
        if m:
            files.append((int(m.group(1)), int(m.group(2)), f))
    return [f for _, _, f in sorted(files)]


def walk_blocks(blocks):
    for b in blocks or []:
        yield b
        for k in ('solution', 'blocks'):
            if isinstance(b.get(k), list):
                yield from walk_blocks(b[k])


def block_text(b):
    parts = []
    for k in ('text', 'term', 'title', 'problem', 'caption', 'goal', 'observation', 'conclusion'):
        if isinstance(b.get(k), str):
            parts.append(b[k])
    for k in ('items', 'steps', 'materials', 'given'):
        if isinstance(b.get(k), list):
            parts += [x for x in b[k] if isinstance(x, str)]
    return norm(' '.join(parts))


def contains(hay, ph):
    # whole-word-ish containment (allow the Arabic article / prefixes before the phrase)
    return re.search(r'(^|\s|[وفبلك]|ال)' + re.escape(ph) + r'($|\s)', hay) is not None


LESSONS = []
for f in lesson_files():
    try:
        d = json.load(open(f, encoding='utf-8'))
    except Exception as e:
        print('skip', f, e)
        continue
    LESSONS.append(d)


def first_page_mentioning(lesson, phs):
    for b in walk_blocks(lesson.get('blocks')):
        t = block_text(b)
        if any(contains(t, p) for p in phs) and isinstance(b.get('page'), int):
            return b['page']
    return (lesson.get('pages') or [None])[0]


def find(term):
    phs = phrases(term)
    if term in MANUAL:
        lid = MANUAL[term]
        if lid is None:
            return None
        fixed_page = None
        if isinstance(lid, tuple):
            lid, fixed_page = lid
        for L in LESSONS:
            if L['id'] == lid:
                defn = None
                for b in walk_blocks(L['blocks']):
                    if b.get('type') == 'definition' and norm(b['term']) in phs:
                        return dict(lesson=lid, page=b['page'], definition=b['text'], how='manual+definition')
                return dict(lesson=lid, page=fixed_page or first_page_mentioning(L, phs), definition=None, how='manual')
        return None
    # 1. definition blocks
    for L in LESSONS:
        for b in walk_blocks(L['blocks']):
            if b.get('type') == 'definition' and norm(b.get('term', '')) in phs:
                return dict(lesson=L['id'], page=b.get('page'), definition=b.get('text'), how='definition')
    # 2. headings
    for L in LESSONS:
        for b in walk_blocks(L['blocks']):
            if b.get('type') == 'heading' and any(contains(norm(b.get('text', '')), p) for p in phs):
                return dict(lesson=L['id'], page=b.get('page'), definition=None, how='heading')
    # 3. title / keyTerms
    for L in LESSONS:
        keys = [norm(L.get('title', ''))] + [norm(k) for k in L.get('keyTerms', []) if isinstance(k, str)]
        if any(any(contains(k, p) or k == p for k in keys) for p in phs):
            return dict(lesson=L['id'], page=first_page_mentioning(L, phs), definition=None, how='keyTerms')
    return None


out, report = [], []
for ar, en, printed, gpage in G:
    e = {"term": ar, "en": en}
    hit = find(ar)
    if hit and hit.get('definition'):
        e["definition"] = hit['definition']
    if hit:
        e["lesson"] = hit['lesson']
        e["page"] = hit['page'] or gpage
    else:
        e["page"] = gpage
    out.append(e)
    report.append((ar, hit['lesson'] if hit else '-', hit['how'] if hit else '', e['page']))

with open(OUT, 'w', encoding='utf-8') as f:
    json.dump(out, f, ensure_ascii=False, indent=1)
    f.write('\n')

linked = sum(1 for r in report if r[1] != '-')
for r in report:
    print(f"{r[1]:7s} {r[2]:17s} p{r[3]:<4} {r[0]}")
print(f"\n{len(out)} entries, {linked} linked, {sum(1 for e in out if 'definition' in e)} with definition -> {OUT}")

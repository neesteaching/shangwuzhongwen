package com.example.data

import com.example.data.model.RevisionQuestion

/**
 * Curated bank of 100% standalone, unambiguous questions across all 10 lessons.
 * Every question makes complete sense on its own without needing to recall a specific dialogue's numbers,
 * and every question has exactly ONE unambiguous correct answer, plus full Pinyin and Meaning feedback.
 */
object RevisionQuestionBank {

    data class CuratedItem(
        val lessonId: String,
        val lessonTag: String,
        val kind: String, // "situation", "cloze", "idiom", "trade", "grammar"
        val prompt: String,
        val correctOpt: String,
        val distractors: List<String>,
        val answerZh: String,
        val meaning: String,
        val zhAudio: String? = null
    )

    val curatedItems: List<CuratedItem> = listOf(
        // ==================== LESSON 1 ====================
        CuratedItem(
            lessonId = "l1",
            lessonTag = "第1课 · L1",
            kind = "situation",
            prompt = "在商务会谈中，如果你想礼貌地称呼对方的银行，最恰当的表达是哪一项？",
            correctOpt = "贵行",
            distractors = listOf("本行", "我行", "你银行"),
            answerZh = "贵行",
            meaning = "\"Your esteemed bank\" — 贵 (guì) is the honorific prefix for the other party's organization (贵厂, 贵公司, 贵行, 贵校). Never use 贵 for your own company.",
            zhAudio = "贵行"
        ),
        CuratedItem(
            lessonId = "l1",
            lessonTag = "第1课 · L1",
            kind = "cloze",
            prompt = "这家汽车有限公司______1982年，是一家中外合资企业，现有职工一万五千人。",
            correctOpt = "成立于",
            distractors = listOf("引进于", "控制于", "浏览于"),
            answerZh = "这家汽车有限公司成立于1982年，是一家中外合资企业。",
            meaning = "\"This auto Co., Ltd. was founded in 1982 and is a Sino-foreign joint venture.\" 成立于 (chéng lì yú) = to be founded/established in.",
            zhAudio = "这家汽车有限公司成立于1982年，是一家中外合资企业。"
        ),
        CuratedItem(
            lessonId = "l1",
            lessonTag = "第1课 · L1",
            kind = "idiom",
            prompt = "客户称赞产品设计非常有创意、跟别的品牌都不一样，最适合用哪个成语形容？",
            correctOpt = "与众不同",
            distractors = listOf("两败俱伤", "和气生财", "一式两份"),
            answerZh = "与众不同",
            meaning = "\"Distinctive / out of the ordinary\" — literally 'different from the crowd', commonly used to praise unique product design.",
            zhAudio = "与众不同"
        ),
        CuratedItem(
            lessonId = "l1",
            lessonTag = "第1课 · L1",
            kind = "cloze",
            prompt = "我们厂前几年从德国______了一条全自动生产线，全部用电脑控制，产量大大提高了。",
            correctOpt = "引进",
            distractors = listOf("浏览", "投诉", "延期"),
            answerZh = "我们厂从德国引进了一条全自动生产线。",
            meaning = "\"Our factory introduced/imported a fully automatic production line from Germany.\" 引进 (yǐn jìn) = to bring in / introduce technology or equipment.",
            zhAudio = "我们厂从德国引进了一条全自动生产线。"
        ),
        CuratedItem(
            lessonId = "l1",
            lessonTag = "第1课 · L1",
            kind = "grammar",
            prompt = "去年我们的国内市场占有率为20%，______全国第二位。",
            correctOpt = "排在",
            distractors = listOf("占地", "设立", "控制"),
            answerZh = "去年我们的国内市场占有率为20%，排在全国第二位。",
            meaning = "\"Last year our domestic market share was 20%, ranking 2nd nationwide.\" 排在 + 第X位 = to rank Xth.",
            zhAudio = "去年我们的国内市场占有率为20%，排在全国第二位。"
        ),

        // ==================== LESSON 2 ====================
        CuratedItem(
            lessonId = "l2",
            lessonTag = "第2课 · L2",
            kind = "situation",
            prompt = "在公司会议上，主持人想请参会人员自由发表意见，应该怎么说？",
            correctOpt = "下面请大家自由发言，说说自己的看法。",
            distractors = listOf("没有其他问题的话，今天的会就散会。", "那很遗憾，我们只能谈到这儿了。", "请把检测报告和索赔值发给我。"),
            answerZh = "下面请大家自由发言，说说自己的看法。",
            meaning = "\"Now let's open the floor — please share your thoughts freely.\" Standard phrase for a meeting chair to invite open discussion.",
            zhAudio = "下面请大家自由发言，说说自己的看法。"
        ),
        CuratedItem(
            lessonId = "l2",
            lessonTag = "第2课 · L2",
            kind = "idiom",
            prompt = "如果两家竞争公司互相大幅度降价打价格战，最终双方利润都受损，这叫什么？",
            correctOpt = "两败俱伤",
            distractors = listOf("和气生财", "与众不同", "一分钱一分货"),
            answerZh = "两败俱伤",
            meaning = "\"Both sides suffer / lose-lose outcome\" — literally 'both defeated and both injured', used when warning against price wars.",
            zhAudio = "两败俱伤"
        ),
        CuratedItem(
            lessonId = "l2",
            lessonTag = "第2课 · L2",
            kind = "trade",
            prompt = "在销售报告中，把“今年第一季度”和“去年第一季度”的销售额进行比较，叫作______。",
            correctOpt = "同比",
            distractors = listOf("环比", "持平", "分别"),
            answerZh = "同比",
            meaning = "\"Year-on-year (YoY)\" — 同比 (tóng bǐ) compares to the same period last year, whereas 环比 (huán bǐ) compares to the immediately preceding period.",
            zhAudio = "同比"
        ),
        CuratedItem(
            lessonId = "l2",
            lessonTag = "第2课 · L2",
            kind = "trade",
            prompt = "在销售报告中，把“今年3月”和“今年2月（上个月）”的销量进行比较，叫作______。",
            correctOpt = "环比",
            distractors = listOf("同比", "淡季", "旺季"),
            answerZh = "环比",
            meaning = "\"Month-on-month / quarter-on-quarter (MoM/QoQ)\" — 环比 (huán bǐ) compares consecutive periods.",
            zhAudio = "环比"
        ),
        CuratedItem(
            lessonId = "l2",
            lessonTag = "第2课 · L2",
            kind = "grammar",
            prompt = "A公司和B公司的市场占有率______为29%和18%。（matched in order）",
            correctOpt = "分别",
            distractors = listOf("仅次于", "超过", "同比"),
            answerZh = "A公司和B公司的市场占有率分别为29%和18%。",
            meaning = "\"Company A and Company B's market shares are 29% and 18% respectively.\" 分别 (fēn bié) = respectively.",
            zhAudio = "A公司和B公司的市场占有率分别为29%和18%。"
        ),
        CuratedItem(
            lessonId = "l2",
            lessonTag = "第2课 · L2",
            kind = "cloze",
            prompt = "现代消费者挑选商品时不只看价格低不低，更看重质量、设计和服务综合起来的______。",
            correctOpt = "性价比",
            distractors = listOf("售后服务", "热线电话", "占地面积"),
            answerZh = "消费者更看重产品的性价比。",
            meaning = "\"Value for money / cost-performance ratio\" — 性价比 (xìng jià bǐ) balances performance/quality against price.",
            zhAudio = "消费者更看重产品的性价比。"
        ),

        // ==================== LESSON 3 ====================
        CuratedItem(
            lessonId = "l3",
            lessonTag = "第3课 · L3",
            kind = "idiom",
            prompt = "客户嫌这款环保冰箱比普通冰箱贵，销售人员想解释“质量好自然价格高”，最地道的是哪句俗话？",
            correctOpt = "一分钱一分货",
            distractors = listOf("两败俱伤", "和气生财", "小心轻放"),
            answerZh = "一分钱一分货",
            meaning = "\"You get what you pay for\" — a classic Chinese business proverb justifying higher quality with a higher price.",
            zhAudio = "一分钱一分货"
        ),
        CuratedItem(
            lessonId = "l3",
            lessonTag = "第3课 · L3",
            kind = "cloze",
            prompt = "这辆折叠自行车可以在20秒钟之内不用任何工具______起来，放进汽车行李箱里。",
            correctOpt = "折叠",
            distractors = listOf("索赔", "赔偿", "违约"),
            answerZh = "这辆折叠自行车可以在20秒钟之内折叠起来。",
            meaning = "\"This folding bicycle can be folded up within 20 seconds.\" 折叠 (zhé dié) = to fold; 展开 (zhǎn kāi) = to unfold.",
            zhAudio = "这辆折叠自行车可以在20秒钟之内折叠起来。"
        ),
        CuratedItem(
            lessonId = "l3",
            lessonTag = "第3课 · L3",
            kind = "situation",
            prompt = "在英文或中文商务推销信的结尾，常写上哪四个字表示“Respectfully wishing you business prosperity”？",
            correctOpt = "敬祝商祺",
            distractors = listOf("小心轻放", "一式两份", "和气生财"),
            answerZh = "敬祝商祺",
            meaning = "\"Respectfully wishing you business well-being\" — formal salutation closing a Chinese business letter.",
            zhAudio = "敬祝商祺"
        ),
        CuratedItem(
            lessonId = "l3",
            lessonTag = "第3课 · L3",
            kind = "cloze",
            prompt = "这款球拍采用碳素纤维制成，和传统木质球拍相比，重量很轻，而且非常结实______。",
            correctOpt = "耐用",
            distractors = listOf("破损", "贬值", "推迟"),
            answerZh = "这款球拍重量很轻，而且非常结实耐用。",
            meaning = "\"This racket is lightweight, sturdy, and durable.\" 耐用 (nài yòng) = durable.",
            zhAudio = "这款球拍重量很轻，而且非常结实耐用。"
        ),
        CuratedItem(
            lessonId = "l3",
            lessonTag = "第3课 · L3",
            kind = "cloze",
            prompt = "如果您对我们的新产品感兴趣，可以查阅随信______的产品目录和图片。",
            correctOpt = "附上",
            distractors = listOf("退货", "占线", "投诉"),
            answerZh = "您可以查阅随信附上的产品目录和图片。",
            meaning = "\"You may review the product catalog and photos enclosed with this letter.\" 附上 (fù shàng) = to enclose / attach.",
            zhAudio = "您可以查阅随信附上的产品目录和图片。"
        ),

        // ==================== LESSON 4 ====================
        CuratedItem(
            lessonId = "l4",
            lessonTag = "第4课 · L4",
            kind = "situation",
            prompt = "当双方在价格上实在谈不拢、打算礼貌结束谈判但仍留余地时，应该怎么说？",
            correctOpt = "那很遗憾，我们只能谈到这儿了，希望下次有机会合作。",
            distractors = listOf("这已经是成本价，你们不要就算了。", "我们向贵公司索赔五万美元。", "请马上把订单传真过来并打七折。"),
            answerZh = "那很遗憾，我们只能谈到这儿了，希望下次有机会合作。",
            meaning = "\"That's regrettable — we can only end our talks here. Hope we have a chance to cooperate next time.\" Diplomatic way to close an unsuccessful negotiation.",
            zhAudio = "那很遗憾，我们只能谈到这儿了，希望下次有机会合作。"
        ),
        CuratedItem(
            lessonId = "l4",
            lessonTag = "第4课 · L4",
            kind = "grammar",
            prompt = "“______贵公司是我们的老客户，我们决定再优惠5%。”（Taking into account...）",
            correctOpt = "考虑到",
            distractors = listOf("仅次于", "有助于", "按照"),
            answerZh = "考虑到贵公司是我们的老客户，我们决定再优惠5%。",
            meaning = "\"Considering your company is our long-time client, we decided to offer another 5% discount.\" 考虑到 = taking into account / considering.",
            zhAudio = "考虑到贵公司是我们的老客户，我们决定再优惠5%。"
        ),
        CuratedItem(
            lessonId = "l4",
            lessonTag = "第4课 · L4",
            kind = "trade",
            prompt = "在国际贸易术语中，由卖方负责租船订舱并支付运费和保险费（Cost, Insurance and Freight）的是哪一项？",
            correctOpt = "CIF（成本加保险费加运费）",
            distractors = listOf("FOB（装运港船上交货）", "CFR（成本加运费）", "D/P（付款交单）"),
            answerZh = "成本加保险费加运费",
            meaning = "CIF = Cost, Insurance, and Freight (成本加保险费加运费). Seller pays both freight and insurance to the destination port; risk transfers at the port of shipment.",
            zhAudio = "成本加保险费加运费"
        ),
        CuratedItem(
            lessonId = "l4",
            lessonTag = "第4课 · L4",
            kind = "trade",
            prompt = "在国际贸易术语 FOB（装运港船上交货）条件下，货物越过装运港船舷后的运输风险由谁承担？",
            correctOpt = "买方（进口商）承担",
            distractors = listOf("卖方（出口商）承担", "货运公司无条件承担", "银行承担"),
            answerZh = "装运港船上交货",
            meaning = "Under FOB (Free On Board), the seller's delivery obligation finishes once goods cross the ship's rail at the port of shipment; the buyer bears freight, insurance, and transit risk.",
            zhAudio = "装运港船上交货"
        ),
        CuratedItem(
            lessonId = "l4",
            lessonTag = "第4课 · L4",
            kind = "cloze",
            prompt = "这份报价单的______是两周，超过两周如果原材料成本上涨，价格可能需要重新核定。",
            correctOpt = "有效期",
            distractors = listOf("满意度", "售后服务", "占有率"),
            answerZh = "这份报价单的有效期是两周。",
            meaning = "\"The validity period of this quotation sheet is two weeks.\" 有效期 (yǒu xiào qī) = period of validity.",
            zhAudio = "这份报价单的有效期是两周。"
        ),

        // ==================== LESSON 5 ====================
        CuratedItem(
            lessonId = "l5",
            lessonTag = "第5课 · L5",
            kind = "situation",
            prompt = "买家急需一批笔记本电脑，原定海运太慢，想改成空运并表示自己付多出来的运费，怎么表达最自然？",
            correctOpt = "能不能改成空运？我们急需这批货，运费由我们公司承担。",
            distractors = listOf("海运太快了，请推迟到下个月再装运。", "这批货我们不要了，请马上退还定金。", "请把这批货改成木板箱并加包装带。"),
            answerZh = "能不能改成空运？我们急需这批货，运费由我们公司承担。",
            meaning = "\"Could we switch to air freight? We need the goods urgently, and our company will bear the freight cost.\"",
            zhAudio = "能不能改成空运？我们急需这批货，运费由我们公司承担。"
        ),
        CuratedItem(
            lessonId = "l5",
            lessonTag = "第5课 · L5",
            kind = "cloze",
            prompt = "空调是一种______很强的商品，每年六七月份才是销售旺季，所以必须在五月前到货。",
            correctOpt = "季节性",
            distractors = listOf("人性化", "透明度", "灵活性"),
            answerZh = "空调是一种季节性很强的商品。",
            meaning = "\"Air conditioners are a highly seasonal product.\" 季节性 (jì jié xìng) = seasonality.",
            zhAudio = "空调是一种季节性很强的商品。"
        ),
        CuratedItem(
            lessonId = "l5",
            lessonTag = "第5课 · L5",
            kind = "cloze",
            prompt = "这批商品我们仓库里有______，不需要重新生产，收到定金后可以马上装运。",
            correctOpt = "现货",
            distractors = listOf("淡季", "差距", "分歧"),
            answerZh = "这批商品我们仓库里有现货。",
            meaning = "\"We have ready stock of these goods in our warehouse.\" 现货 (xiàn huò) = goods on hand / in stock.",
            zhAudio = "这批商品我们仓库里有现货。"
        ),
        CuratedItem(
            lessonId = "l5",
            lessonTag = "第5课 · L5",
            kind = "trade",
            prompt = "在中文日期表达中，“5月上旬”指的是五月的哪几天？",
            correctOpt = "5月1日到5月10日",
            distractors = listOf("5月11日到5月20日", "5月21日到5月31日", "5月15日到5月30日"),
            answerZh = "上旬",
            meaning = "Chinese divides a month into three 10-day periods: 上旬 (1st–10th), 中旬 (11th–20th), and 下旬 (21st–end of month).",
            zhAudio = "上旬"
        ),

        // ==================== LESSON 6 ====================
        CuratedItem(
            lessonId = "l6",
            lessonTag = "第6课 · L6",
            kind = "trade",
            prompt = "国际贸易中，英文缩写 L/C（需要买方在银行开立并缴纳保证金）对应的中文付款方式是______。",
            correctOpt = "信用证",
            distractors = listOf("电汇", "付款交单", "现金交易"),
            answerZh = "信用证",
            meaning = "信用证 (xìn yòng zhèng) = Letter of Credit (L/C). 付款交单 = D/P (Documents against Payment). 电汇 = T/T (Telegraphic Transfer).",
            zhAudio = "信用证"
        ),
        CuratedItem(
            lessonId = "l6",
            lessonTag = "第6课 · L6",
            kind = "cloze",
            prompt = "买方担心在银行开立信用证需要交一大笔保证金，这会占用现金，影响公司的______。",
            correctOpt = "资金周转",
            distractors = listOf("占地面积", "售后服务", "市场报告"),
            answerZh = "交一大笔保证金会影响公司的资金周转。",
            meaning = "\"Paying a large security deposit affects the company's cash flow / capital turnover.\" 资金周转 (zī jīn zhōu zhuǎn) = cash flow.",
            zhAudio = "交一大笔保证金会影响公司的资金周转。"
        ),
        CuratedItem(
            lessonId = "l6",
            lessonTag = "第6课 · L6",
            kind = "grammar",
            prompt = "请仔细核对贵公司的开户银行和账号后发传真确认，______汇款时出错。（so as to avoid...）",
            correctOpt = "以免",
            distractors = listOf("以便", "因为", "即使"),
            answerZh = "请发传真确认一下，以免汇款时出错。",
            meaning = "\"Please send a fax to confirm, lest an error occur during transfer.\" 以免 (yǐ miǎn) = so as to avoid / lest (negative outcome); 以便 (yǐ biàn) = in order to (desired outcome).",
            zhAudio = "请发传真确认一下，以免汇款时出错。"
        ),
        CuratedItem(
            lessonId = "l6",
            lessonTag = "第6课 · L6",
            kind = "cloze",
            prompt = "由于最近美元一直在______，汇率波动较大，双方同意改用欧元进行结算。",
            correctOpt = "贬值",
            distractors = listOf("生效", "破损", "加固"),
            answerZh = "最近美元一直在贬值，双方同意用欧元结算。",
            meaning = "\"Recently the USD has been depreciating, so both sides agreed to settle in Euros.\" 贬值 (biǎn zhí) = to depreciate in value.",
            zhAudio = "最近美元一直在贬值，双方同意用欧元结算。"
        ),

        // ==================== LESSON 7 ====================
        CuratedItem(
            lessonId = "l7",
            lessonTag = "第7课 · L7",
            kind = "idiom",
            prompt = "为了防止易碎品在搬运过程中被摔坏，纸箱外包装上最常标明哪四个字？",
            correctOpt = "小心轻放",
            distractors = listOf("敬祝商祺", "两败俱伤", "一式两份"),
            answerZh = "小心轻放",
            meaning = "\"Handle with care\" — standard shipping label printed on outer cartons for fragile goods.",
            zhAudio = "小心轻放"
        ),
        CuratedItem(
            lessonId = "l7",
            lessonTag = "第7课 · L7",
            kind = "trade",
            prompt = "在包装箱标签上，“Gross Weight（包含商品和包装箱的总重量）”在中文里叫作______。",
            correctOpt = "毛重",
            distractors = listOf("净重", "体积", "数量"),
            answerZh = "毛重",
            meaning = "毛重 (máo zhòng) = Gross Weight (goods + packaging); 净重 (jìng zhòng) = Net Weight (goods only).",
            zhAudio = "毛重"
        ),
        CuratedItem(
            lessonId = "l7",
            lessonTag = "第7课 · L7",
            kind = "cloze",
            prompt = "硬纸板箱重量轻、搬运方便，必要的时候我们可以再用包装带把纸箱______一下，海运也不会有问题。",
            correctOpt = "加固",
            distractors = listOf("贬值", "投诉", "延期"),
            answerZh = "必要的时候我们会用包装带加固纸箱。",
            meaning = "\"When necessary we will reinforce the cartons with packing straps.\" 加固 (jiā gù) = to reinforce / strengthen.",
            zhAudio = "必要的时候我们会用包装带加固纸箱。"
        ),
        CuratedItem(
            lessonId = "l7",
            lessonTag = "第7课 · L7",
            kind = "cloze",
            prompt = "在茶具内包装盒上印上具有民族特色的图案，能吸引消费者，非常______产品销售。",
            correctOpt = "有助于",
            distractors = listOf("仅次于", "成立于", "区别于"),
            answerZh = "具有民族特色的图案有助于产品销售。",
            meaning = "\"Patterns with ethnic characteristics contribute to product sales.\" 有助于 (yǒu zhù yú) = to contribute to / help.",
            zhAudio = "具有民族特色的图案有助于产品销售。"
        ),

        // ==================== LESSON 8 ====================
        CuratedItem(
            lessonId = "l8",
            lessonTag = "第8课 · L8",
            kind = "trade",
            prompt = "如果一家公司获得了某品牌在北美地区的“独家代理权”，按照惯例它通常不能做什么？",
            correctOpt = "不能再销售其他公司的同类竞争产品",
            distractors = listOf("不能拿到销售额的佣金", "不能向厂家提交市场报告", "不能向当地零售商供货"),
            answerZh = "作为独家代理，不能再销售其他公司的同类产品。",
            meaning = "Exclusivity works both ways: a sole agent (独家代理) receives exclusive territory rights and commissions, and in return cannot sell competing products or sell outside the assigned territory.",
            zhAudio = "作为独家代理，不能再销售其他公司的同类产品。"
        ),
        CuratedItem(
            lessonId = "l8",
            lessonTag = "第8课 · L8",
            kind = "cloze",
            prompt = "原本的年销售计划是两万台，对方认为太少了，要求数量______，也就是四万台。",
            correctOpt = "翻一番",
            distractors = listOf("打七折", "让一步", "占线"),
            answerZh = "年销售量从两万台翻一番，达到四万台。",
            meaning = "\"Double the annual sales volume from 20,000 to 40,000 units.\" 翻一番 (fān yì fān) = to double (increase by 100%).",
            zhAudio = "年销售量从两万台翻一番，达到四万台。"
        ),
        CuratedItem(
            lessonId = "l8",
            lessonTag = "第8课 · L8",
            kind = "cloze",
            prompt = "我们的佣金率原本是8%，如果贵公司年销量超过三万台，可以把佣金率提高两个______，达到10%。",
            correctOpt = "百分点",
            distractors = listOf("样本", "条款", "字样"),
            answerZh = "如果年销量超过三万台，可以把佣金率提高两个百分点。",
            meaning = "\"If annual sales exceed 30,000 units, the commission rate can be raised by 2 percentage points (from 8% to 10%).\" 百分点 = percentage point.",
            zhAudio = "如果年销量超过三万台，可以把佣金率提高两个百分点。"
        ),

        // ==================== LESSON 9 ====================
        CuratedItem(
            lessonId = "l9",
            lessonTag = "第9课 · L9",
            kind = "idiom",
            prompt = "双方签署合同时都希望出现争议后友好协商、不要伤了合作关系，最适合引用哪句中国俗语？",
            correctOpt = "和气生财",
            distractors = listOf("两败俱伤", "一分钱一分货", "小心轻放"),
            answerZh = "和气生财",
            meaning = "\"Harmony brings wealth\" — emphasizing that maintaining amicable business relationships leads to long-term prosperity.",
            zhAudio = "和气生财"
        ),
        CuratedItem(
            lessonId = "l9",
            lessonTag = "第9课 · L9",
            kind = "cloze",
            prompt = "在合同最后加上一条：“本合同自双方代表签订之日起______。”（takes effect）",
            correctOpt = "生效",
            distractors = listOf("破损", "贬值", "推迟"),
            answerZh = "本合同自签订之日起生效。",
            meaning = "\"This contract takes effect from the date of signing.\" 生效 (shēng xiào) = to take effect / come into force.",
            zhAudio = "本合同自签订之日起生效。"
        ),
        CuratedItem(
            lessonId = "l9",
            lessonTag = "第9课 · L9",
            kind = "grammar",
            prompt = "这是我们公司草拟的一份合同草案，请您先过目，______我们根据您的意见进行修改。（in order to）",
            correctOpt = "以便",
            distractors = listOf("以免", "虽然", "尽管"),
            answerZh = "请您先过目，以便我们根据您的意见进行修改。",
            meaning = "\"Please review it first so that we can revise it according to your comments.\" 以便 (yǐ biàn) = in order to / so that (positive purpose).",
            zhAudio = "请您先过目，以便我们根据您的意见进行修改。"
        ),
        CuratedItem(
            lessonId = "l9",
            lessonTag = "第9课 · L9",
            kind = "cloze",
            prompt = "虽然开始在几个条款上存在一些______，但因为双方都很有诚意，最后还是达成了一致。",
            correctOpt = "分歧",
            distractors = listOf("现货", "毛重", "佣金"),
            answerZh = "虽然开始存在一些分歧，但最后还是达成了一致。",
            meaning = "\"Although there were some disagreements at first, we reached consensus in the end.\" 分歧 (fēn qí) = divergence / disagreement.",
            zhAudio = "虽然开始存在一些分歧，但最后还是达成了一致。"
        ),

        // ==================== LESSON 10 ====================
        CuratedItem(
            lessonId = "l10",
            lessonTag = "第10课 · L10",
            kind = "situation",
            prompt = "查明货物破损确实是己方工作人员失误造成的，出口商想正式向客户致歉并承担责任，怎么说最恰当？",
            correctOpt = "经过调查是我们工作人员的失误，我们对贵公司的损失深表歉意，愿按合同赔偿。",
            distractors = listOf("货物破损跟我们无关，您还是向航空公司索赔吧。", "因为这是淡季，所以出现破损很正常。", "如果你们再多订购一千台，我们就打九折。"),
            answerZh = "经过调查是我们工作人员的失误，我们对贵公司的损失深表歉意，愿按合同赔偿。",
            meaning = "\"Investigation confirmed it was our staff's error. We deeply apologize for your loss and will compensate per the contract.\"",
            zhAudio = "经过调查是我们工作人员的失误，我们对贵公司的损失深表歉意，愿按合同赔偿。"
        ),
        CuratedItem(
            lessonId = "l10",
            lessonTag = "第10课 · L10",
            kind = "cloze",
            prompt = "如果检测报告证明货物受损的情况______，出口方将按照合同条款赔偿一切损失。",
            correctOpt = "属实",
            distractors = listOf("畅销", "新颖", "占线"),
            answerZh = "如果情况属实，我们将按照合同赔偿一切损失。",
            meaning = "\"If the situation is confirmed to be true, we will compensate all losses per the contract.\" 属实 (shǔ shí) = to turn out to be true / verified.",
            zhAudio = "如果情况属实，我们将按照合同赔偿一切损失。"
        ),
        CuratedItem(
            lessonId = "l10",
            lessonTag = "第10课 · L10",
            kind = "grammar",
            prompt = "注意区分“索赔”和“赔偿”：买方因为货物损坏向卖方要求赔款叫“______”；卖方认可责任后赔钱给买方叫“______”。",
            correctOpt = "索赔；赔偿",
            distractors = listOf("赔偿；索赔", "退款；索赔", "索赔；投诉"),
            answerZh = "买方向卖方索赔；卖方按照合同赔偿损失。",
            meaning = "索赔 (suǒ péi) = to file/demand a claim (buyer → seller); 赔偿 (péi cháng) = to compensate / pay damages (liable party → injured party).",
            zhAudio = "买方向卖方索赔；卖方按照合同赔偿损失。"
        )
    )

    /**
     * Groups of synonymous or overlapping words so we never use one as a distractor for the other in vocab tests.
     */
    val synonymGroups: List<Set<String>> = listOf(
        setOf("订货", "订购"),
        setOf("报价", "报价单"),
        setOf("独家代理", "代理权"),
        setOf("包装", "内包装", "外包装"),
        setOf("运输", "装运"),
        setOf("同意", "一致"),
        setOf("协商", "谈判"),
        setOf("回复", "确认"),
        setOf("签字", "签订"),
        setOf("退货", "更换"),
        setOf("推迟", "延期", "拖"),
        setOf("节省", "节能"),
        setOf("优点", "优势")
    )

    fun areConfusable(wordA: String, wordB: String): Boolean {
        if (wordA == wordB) return true
        return synonymGroups.any { group -> wordA in group && wordB in group }
    }

    fun toRevisionQuestion(item: CuratedItem): RevisionQuestion {
        val taggedOpts = (item.distractors.map { it to false } + (item.correctOpt to true)).shuffled()
        val correctIdx = taggedOpts.indexOfFirst { it.second }
        val opts = taggedOpts.map { it.first }
        // Generate option pinyins only if options contain CJK characters
        val optPinyins = opts.map { opt ->
            if (opt.any { it in '\u4E00'..'\u9FFF' }) PinyinHelper.getPinyin(opt) else ""
        }
        return RevisionQuestion(
            kind = item.kind,
            lessonTag = item.lessonTag,
            prompt = item.prompt,
            zhAudio = item.zhAudio,
            opts = opts,
            answerIdx = if (correctIdx >= 0) correctIdx else 0,
            answerZh = item.answerZh,
            answerPinyin = PinyinHelper.getPinyin(item.answerZh),
            meaning = item.meaning,
            optionPinyins = optPinyins
        )
    }
}

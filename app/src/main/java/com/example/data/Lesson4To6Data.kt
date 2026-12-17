package com.example.data

import com.example.data.model.*

val Lesson4 = Lesson(
    id = "l4",
    colorHex = "#7A3E9C",
    num = "第四课 · Lesson 4",
    zh = "贵公司的报价是多少",
    en = "What's Your Quotation?",
    intro = "The heart of negotiation: quoting a price, asking for a discount, making and refusing concessions — by phone, in person, and by letter — plus a primer on international trade terms (FOB / CFR / CIF).",
    dialogues = listOf(
        DialogueScene(
            scene = "电话议价 Bargaining by phone",
            lines = listOf(
                DialogueLine("史密斯", "王经理，您好！我们对贵公司新研发的节能冰箱很感兴趣，决定订购500台，贵公司的报价是多少？", "Hello Manager Wang! We're very interested in your new energy-saving fridge and have decided to order 500 units — what's your quoted price?"),
                DialogueLine("王经理", "现在这款冰箱在市场上很畅销，我们的报价是每台800美元。", "This model is selling very well right now — our quote is $800 per unit."),
                DialogueLine("史密斯", "800美元？你们的报价太高了，现在市场上同类产品的价格一般在600美元左右。", "$800? That's too high — similar products on the market are generally around $600."),
                DialogueLine("王经理", "中国有句俗话说\"一分钱一分货\"，这款冰箱质量好、环保节能、深受消费者欢迎，价格高一些很正常。", "As the Chinese saying goes, \"you get what you pay for\" — this fridge is high quality, eco-friendly, and very popular, so a higher price is normal."),
                DialogueLine("史密斯", "但是800美元的报价实在太高了，我们不能接受，能不能给我们打个折扣？", "But $800 is really too high — we can't accept it. Could you offer us a discount?"),
                DialogueLine("王经理", "您是我们的老客户，我们给您优惠3%。", "You're a long-time customer, so we'll give you a 3% discount."),
                DialogueLine("史密斯", "谢谢您做出了让步，但3%少了点，如果我们增加订购量，能不能多打点折扣？", "Thanks for the concession, but 3% is a bit little — if we increase our order, could you offer more of a discount?"),
                DialogueLine("王经理", "如果订购1000台以上，可以优惠5%，这已经是最低价了。", "If you order 1000+ units, we can offer 5% off — this is already the lowest price."),
                DialogueLine("史密斯", "这个价格比较合理，我们打算订购1200台。", "That price is reasonable — we plan to order 1200 units."),
                DialogueLine("王经理", "我们的报价有效期是两周，希望贵公司尽快下订单。", "Our quote is valid for two weeks — please place the order soon."),
                DialogueLine("史密斯", "好的，我明天就可以把订单传真给你们。", "Sure, I can fax you the order tomorrow.")
            ),
            questions = listOf(
                "史密斯先生为什么给王经理打电话？",
                "这种新款冰箱的报价是多少？史密斯先生能接受吗？",
                "为什么这款冰箱的价格比较高？",
                "王经理第一次同意优惠多少？最后优惠了多少？优惠的条件是什么？",
                "这款冰箱的最后报价是多少美元？史密斯先生订购了多少台？",
                "报价的有效期是多长时间？"
            )
        ),
        DialogueScene(
            scene = "当面进一步议价 Bargaining further, in person",
            lines = listOf(
                DialogueLine("客户", "李经理您好，你们发来的报价单已经收到了。贵公司的报价太高了，我们没有办法接受。", "Hello Manager Li, we've received the quotation sheet you sent. Your quote is too high — we can't accept it."),
                DialogueLine("李经理", "现在生产成本增加，国际市场的价格都在上涨，我们的报价已经很优惠了。", "Production costs are rising right now, and international prices are all going up — our quote is already quite favorable."),
                DialogueLine("客户", "其他几家公司的报价比贵公司要低15%左右，你们的报价没有竞争力。", "Other companies' quotes are about 15% lower than yours — your price isn't competitive."),
                DialogueLine("李经理", "我们产品的质量是一流的，公司信誉也非常好，这个报价还是比较合理的。", "Our product quality is top-notch and our company reputation is excellent — this quote is still quite reasonable."),
                DialogueLine("客户", "这么高的报价，我们真的不能接受，能不能给我们打个折扣？", "We really can't accept such a high quote — could you offer us a discount?"),
                DialogueLine("李经理", "考虑到我们双方以后的合作，我们可以优惠5%。", "Considering our future cooperation, we can offer 5% off."),
                DialogueLine("客户", "5%离我们期望的价格还有一定差距，我们希望能优惠10%。", "5% is still some distance from what we expected — we'd like 10% off."),
                DialogueLine("李经理", "优惠5%已经是我们的成本价了，不能再降价了。", "5% off is already our cost price — we can't lower it any further."),
                DialogueLine("客户", "这样吧，我们各让一步，7%怎么样？", "How about this — let's both compromise a little. What about 7%?"),
                DialogueLine("李经理", "很抱歉，我们最多降价5%，真的无法再让步了。", "I'm sorry, 5% is the most we can lower — we really can't concede any further."),
                DialogueLine("客户", "那很遗憾，我们只能谈到这儿了。", "That's a shame — we can only end the discussion here, then."),
                DialogueLine("李经理", "我们也很遗憾，希望下次有机会合作。", "We're sorry too — we hope for a chance to work together next time.")
            ),
            questions = listOf(
                "客户认为李经理的报价怎么样？",
                "李经理认为报价合理吗？为什么？",
                "李经理的报价和其他公司比有竞争力吗？",
                "李经理同意优惠多少？为什么要给对方打折扣？",
                "客户能接受优惠5%的报价吗？他期望的价格是多少？",
                "李经理同意客户的还价吗？为什么？",
                "这次谈判的结果怎么样？"
            )
        ),
        DialogueScene(
            scene = "议价信（阅读）Negotiation letter (reading)",
            lines = listOf(
                DialogueLine("信件", "遗憾的是，贵公司每台节能冰箱的报价是800美元，这个价格对我们来说太高了，我们无法接受。", "Unfortunately, your quote of $800 per energy-saving fridge is too high for us — we cannot accept it."),
                DialogueLine("信件", "现在各大厂商新研发的冰箱都已经上市，市场竞争激烈，厂商大打价格战，冰箱的价格一直在下降。", "New fridges from major manufacturers have all hit the market — competition is fierce, manufacturers are waging price wars, and fridge prices keep falling."),
                DialogueLine("信件", "希望贵公司能考虑到国际市场的情况，降低报价。我们期望的价格是每台700美元，不知道贵公司能否接受？", "We hope your company will consider the international market situation and lower your quote. We expect $700 per unit — we wonder if that would be acceptable?")
            ),
            questions = listOf(
                "史密斯先生要订购什么产品？",
                "王经理的报价是多少？",
                "史密斯先生认为对方的报价怎么样？为什么？",
                "王经理公司的产品有什么优势？",
                "史密斯先生的还价是多少？他有什么建议？"
            )
        )
    ),
    vocabGroups = listOf(
        VocabGroup(
            label = "Dialogue 1 · 电话议价",
            words = listOf(
                VocabWord("订购", "动", "to place an order", "dìng gòu"),
                VocabWord("报价", "名", "quoted price", "bào jià"),
                VocabWord("同类", "形", "similar, same kind", "tóng lèi"),
                VocabWord("折扣", "名", "discount", "zhé kòu"),
                VocabWord("优惠", "动", "to offer a discount", "yōu huì"),
                VocabWord("让步", "动", "to concede", "ràng bù"),
                VocabWord("合理", "形", "reasonable", "hé lǐ"),
                VocabWord("有效期", "名", "period of validity", "yǒu xiào qī"),
                VocabWord("订单", "名", "order form", "dìng dān")
            )
        ),
        VocabGroup(
            label = "Dialogue 2 · 当面进一步议价",
            words = listOf(
                VocabWord("报价单", "名", "quotation sheet", "bào jià dān"),
                VocabWord("成本", "名", "cost", "chéng běn"),
                VocabWord("上涨", "动", "to rise (price)", "shàng zhǎng"),
                VocabWord("竞争力", "名", "competitiveness", "jìng zhēng lì"),
                VocabWord("信誉", "名", "reputation, credibility", "xìn yù"),
                VocabWord("期望", "动", "to expect", "qī wàng"),
                VocabWord("差距", "名", "gap", "chā jù"),
                VocabWord("成本价", "名", "cost price", "chéng běn jià"),
                VocabWord("遗憾", "形", "regrettable, a pity", "yí hàn")
            )
        ),
        VocabGroup(
            label = "Dialogue 3 · 议价信",
            words = listOf(
                VocabWord("回复", "动", "to reply", "huí fù"),
                VocabWord("优势", "名", "advantage", "yōu shì"),
                VocabWord("我方", "名", "our side", "wǒ fāng"),
                VocabWord("重新", "副", "again, anew", "chóng xīn")
            )
        )
    ),
    grammar = listOf(
        GrammarPoint(
            title = "Quoting a price",
            body = "贵公司的报价是多少? (What's your quoted price?) → 我们的报价是每台...美元 (Our quote is $... per unit).",
            examples = listOf(
                GrammarExample("贵公司的报价是多少？", "What's your company's quoted price?"),
                GrammarExample("我们的报价是每台800美元。", "Our quote is $800 per unit.")
            ),
            practice = listOf(
                GrammarPractice("mc", "贵公司的___是多少？", listOf("报价", "成本", "让步"), 0)
            )
        ),
        GrammarPoint(
            title = "Asking for a discount",
            body = "能不能给我们打个折扣? / 能不能优惠…%? — the standard way to open a request for a lower price.",
            examples = listOf(
                GrammarExample("能不能给我们打个折扣？", "Could you give us a discount?")
            ),
            practice = listOf(
                GrammarPractice("mc", "能不能给我们___？", listOf("打个折扣", "让一步", "报价单"), 0)
            )
        ),
        GrammarPoint(
            title = "\"考虑到……\" — \"considering / taking into account …\"",
            body = "考虑到 + reason + ，+ result. A polite way to justify a concession or decision.",
            examples = listOf(
                GrammarExample("考虑到我们双方以后的合作，我们可以优惠5%。", "Considering our future cooperation, we can offer 5% off.")
            ),
            practice = listOf(
                GrammarPractice("mc", "___贵公司是老客户，我们决定优惠5%。", listOf("考虑到", "仅次于", "分别"), 0)
            )
        ),
        GrammarPoint(
            title = "Making & refusing further concessions",
            body = "Compromise: 我们各让一步，…%怎么样? Refuse: 这已经是我们的最低价/成本价了，不能再… / 真的无法再让步了.",
            examples = listOf(
                GrammarExample("这样吧，我们各让一步，7%怎么样？", "How about this — let's both compromise. What about 7%?"),
                GrammarExample("我们最多降价5%，真的无法再让步了。", "5% is the most we can lower — we really can't concede further.")
            ),
            practice = listOf(
                GrammarPractice("mc", "这已经是我们的___了，不能再降价。", listOf("成本价", "报价单", "有效期"), 0)
            )
        ),
        GrammarPoint(
            title = "Ending a negotiation politely",
            body = "那很遗憾，我们只能谈到这儿了 (That's a pity — we can only stop here) is a graceful way to end talks without burning the relationship; often followed by 希望下次有机会合作 (hope to cooperate next time).",
            examples = listOf(
                GrammarExample("那很遗憾，我们只能谈到这儿了。", "That's a pity — we can only end the discussion here.")
            ),
            practice = listOf(
                GrammarPractice("mc", "如果谈不成，可以说：那很___，我们只能谈到这儿了。", listOf("遗憾", "合理", "优惠"), 0)
            )
        )
    ),
    fillParagraph = FillParagraph(
        text = "我们想向五星电器集团___500台节能冰箱，这种冰箱现在在市场上很___。他们的___是每台800美元，这个价格太高了，我们不能___。因为我们是老客户，他们同意给我们打个___，优惠3%；如果___1000台以上，可以___5%，报价的___是两周。",
        blanks = listOf("订购", "畅销", "报价", "接受", "折扣", "订购", "优惠", "有效期")
    ),
    mc = listOf(
        MCQuestion("史密斯先生打算订购多少台冰箱？", listOf("500台", "1000台", "1200台", "2000台"), 2),
        MCQuestion("王经理最初的报价是每台多少美元？", listOf("600美元", "700美元", "800美元", "900美元"), 2),
        MCQuestion("如果订购1000台以上，能优惠多少？", listOf("3%", "5%", "7%", "10%"), 1),
        MCQuestion("第二段对话中，客户最终期望优惠多少？李经理同意了吗？", listOf("10%，同意了", "10%，没同意", "7%，同意了", "5%，没同意"), 1),
        MCQuestion("报价单的有效期是多长时间？", listOf("一周", "两周", "一个月", "三个月"), 1)
    ),
    builder = listOf(
        BuilderQuestion("贵公司的___是多少？", listOf("报价", "折扣", "成本"), 0),
        BuilderQuestion("能不能给我们打个___？", listOf("折扣", "信誉", "差距"), 0),
        BuilderQuestion("___我们双方以后的合作，我们可以优惠5%。", listOf("考虑到", "仅次于", "分别"), 0),
        BuilderQuestion("我们最多降价5%，真的无法再___了。", listOf("让步", "订购", "上涨"), 0)
    ),
    incoterms = listOf(
        Incoterm("FOB", "装运港船上交货", "Port of shipment", "Buyer bears risk once goods pass ship's rail"),
        Incoterm("CFR", "成本加运费", "Port of shipment", "Seller pays freight; risk transfers at ship's rail"),
        Incoterm("CIF", "成本加保险费加运费", "Port of shipment", "Seller pays freight + insurance; risk transfers at ship's rail")
    )
)

val Lesson5 = Lesson(
    id = "l5",
    colorHex = "#B26A2E",
    num = "第五课 · Lesson 5",
    zh = "什么时候能交货",
    en = "When Can You Deliver?",
    intro = "Negotiating delivery dates, handling seasonality, and arranging partial shipments. Also covers transportation methods and their pros and cons.",
    dialogues = listOf(
        DialogueScene(
            scene = "电话商议交货日期",
            lines = listOf(
                DialogueLine("客户", "王经理你好，我们订购的1000台空调你们什么时候能交货？", "Manager Wang, when can you deliver the 1000 air conditioners we ordered?"),
                DialogueLine("王经理", "5月底以前交货，您看怎么样？", "By the end of May, how about that?"),
                DialogueLine("客户", "5月底太晚了。空调这种商品的季节性很强，六七月份是销售旺季，5月底交货会影响我们的销售。", "End of May is too late. Air conditioners are very seasonal — June and July are the peak sales season, a late May delivery would affect our sales."),
                DialogueLine("王经理", "那贵公司希望什么时候交货？", "Then when would you like delivery?"),
                DialogueLine("客户", "最好能在5月上旬交货。", "Preferably in the first ten days of May."),
                DialogueLine("王经理", "这恐怕不太可能，时间太紧了，我们来不及准备。", "That's probably not possible — the timeline is too tight, we don't have time to prepare."),
                DialogueLine("客户", "考虑到贵公司的实际情况，我们让一步，交货时间推迟到5月15号，不能再往后拖了，希望贵公司能多想想办法。", "Considering your situation, we'll concede — push delivery to May 15, no later, please try to find a way."),
                DialogueLine("王经理", "您看分两批交货怎么样？这批货的40%，也就是400台，5月15号交货；第二批5月底交货，这样应该不会影响你们的销售。", "How about partial delivery in two batches? 40% — that's 400 units — on May 15, and the rest by end of May. That shouldn't hurt your sales."),
                DialogueLine("客户", "这个办法不错，我们可以接受，希望你们能按时交货。", "That's a good solution, we can accept that. Please ensure timely delivery."),
                DialogueLine("王经理", "放心吧，我们保证按时交货。", "Rest assured, we guarantee delivery on time.")
            ),
            questions = listOf(
                "客户最初希望什么时候交货？",
                "王经理建议分几批交货？",
                "第二批交货时间是什么时候？",
                "关于提前交货，经理担心什么问题？",
                "客户愿意承担哪种运输方式的额外费用？"
            )
        ),
        DialogueScene(
            scene = "讨论运输方式",
            lines = listOf(
                DialogueLine("客户", "张经理，我们订购了1000台笔记本电脑，原来说的是11月下旬以前交货，现在能不能提前到10月底？", "Manager Zhang, we ordered 1000 laptops, originally delivery was by late November. Can we advance it to end of October?"),
                DialogueLine("经理", "产品方面问题不大，我们仓库有现货；运输方面可能会有些问题。", "Product-wise it's fine — we have stock in the warehouse; but transportation might be an issue."),
                DialogueLine("客户", "您的意思是……", "You mean..."),
                DialogueLine("经理", "这批货我们计划用海运，运输时间比较长，而且现在不能马上装运，恐怕很难在10月底交货。", "We planned to ship by sea, which takes longer, and we can't load immediately, so end of October delivery is difficult."),
                DialogueLine("客户", "能不能改成空运？这样能节省很多时间。", "Could we switch to air freight? That would save time."),
                DialogueLine("经理", "空运快是快，就是运费要高很多。", "Air is fast, but the freight cost is much higher."),
                DialogueLine("客户", "这不成问题。我们急需这批货，运费由我们公司承担，最重要的是货物能及时运到我们手上。", "That's no problem. We need the goods urgently, we'll bear the freight cost. What matters is timely delivery."),
                DialogueLine("经理", "那好，我和货运公司联系一下，看什么时候能装运。", "Alright, I'll contact the freight company and check when we can load."),
                DialogueLine("客户", "多谢！如果有消息请尽快通知我。", "Thanks! Please let me know as soon as you have news.")
            ),
            questions = listOf(
                "客户订购了什么产品？他们以前谈好了什么时候交货？",
                "客户为什么给王经理打电话？",
                "对于提前交货，王经理认为有什么问题？",
                "客户怎么解决王经理说的问题？",
                "空运的运费由哪一方承担？",
                "接完电话，王经理应该做什么？"
            )
        )
    ),
    vocabGroups = listOf(
        VocabGroup(
            label = "交货与运输",
            words = listOf(
                VocabWord("交货", "动", "to deliver goods", "jiāo huò"),
                VocabWord("季节性", "名", "seasonality", "jì jié xìng"),
                VocabWord("旺季", "名", "peak season", "wàng jì"),
                VocabWord("影响", "动", "to affect", "yǐng xiǎng"),
                VocabWord("上旬", "名", "first ten days of a month", "shàng xún"),
                VocabWord("紧", "形", "tight", "jǐn"),
                VocabWord("推迟", "动", "to postpone", "tuī chí"),
                VocabWord("拖", "动", "to delay", "tuō"),
                VocabWord("批", "量", "batch", "pī"),
                VocabWord("保证", "动", "to guarantee", "bǎo zhèng"),
                VocabWord("提前", "动", "to advance", "tí qián"),
                VocabWord("现货", "名", "goods on hand", "xiàn huò"),
                VocabWord("运输", "动", "to transport", "yùn shū"),
                VocabWord("海运", "动", "ocean shipping", "hǎi yùn"),
                VocabWord("装运", "动", "to load and transport", "zhuāng yùn"),
                VocabWord("空运", "动", "air freight", "kōng yùn"),
                VocabWord("节省", "动", "to save", "jié shěng"),
                VocabWord("运费", "名", "freight", "yùn fèi"),
                VocabWord("承担", "动", "to bear (expenses)", "chéng dān"),
                VocabWord("货运公司", "名", "freight company", "huò yùn gōng sī")
            )
        )
    ),
    grammar = listOf(
        GrammarPoint(
            title = "Asking and negotiating delivery time",
            body = "询问: 我们订购的…什么时候能交货? / 贵公司希望什么时候交货? / 你们什么时候要货? 答复: …以前交货, 您看怎么样? 推迟/提前: 交货时间推迟到… / 能不能提前到…?",
            examples = listOf(
                GrammarExample("我们订购的1000台空调你们什么时候能交货？", "When can you deliver the 1000 air conditioners we ordered?"),
                GrammarExample("交货时间推迟到5月15号。", "Delivery is postponed to May 15.")
            ),
            practice = listOf(
                GrammarPractice("mc", "我们订购的1000台空调你们什么时候能___？", listOf("交货", "订货", "运输"), 0),
                GrammarPractice("mc", "交货时间___到5月15号。（postpone delivery）", listOf("提前", "推迟", "保证"), 1)
            )
        ),
        GrammarPoint(
            title = "Suggesting partial delivery",
            body = "您看分…批交货怎么样? 第一批…, 第二批…; 建议分批交货; 分两批/三批交货.",
            examples = listOf(
                GrammarExample("您看分两批交货怎么样？第一批400台5月15号交货，第二批5月底交货。", "How about two batches? First 400 units on May 15, second by end of May.")
            ),
            practice = listOf(
                GrammarPractice("mc", "您看分两批___怎么样？", listOf("交货", "订货", "运输"), 0)
            )
        ),
        GrammarPoint(
            title = "Transportation methods and cost sharing",
            body = "我们想用…运输方式; 运费由谁承担? 运费由我们公司承担; 空运/海运/铁路运输.",
            examples = listOf(
                GrammarExample("我们想用空运。", "We'd like to use air freight."),
                GrammarExample("运费由我们公司承担。", "We will bear the freight cost.")
            ),
            practice = listOf(
                GrammarPractice("mc", "我们想用___。", listOf("空运", "确认", "通融"), 0),
                GrammarPractice("mc", "运费由我们公司___。", listOf("承担", "增加", "节省"), 0)
            )
        )
    ),
    fillParagraph = FillParagraph(
        text = "我们从五星电器集团___了1000台空调，我们希望他们能在5月上旬___，因为空调是___很强的商品，六七月份是空调销售的___，最好能在5月份上市。王经理说上旬交货时间太___，他们来不及准备，于是我们把交货时间___到5月15号。王经理建议___交货，第一批5月15号，第二批5月底，并且___按时交货。这个建议不错，不会___我们的销售工作，我接受了。",
        blanks = listOf("订购", "交货", "季节性", "旺季", "紧", "推迟", "分批", "保证", "影响")
    ),
    mc = listOf(
        MCQuestion("客户最初希望什么时候交货？", listOf("5月底", "5月上旬", "5月15号", "6月"), 1),
        MCQuestion("王经理建议分几批交货？", listOf("一批", "两批", "三批", "四批"), 1),
        MCQuestion("第二批交货时间是什么时候？", listOf("5月15号", "5月底", "6月上旬", "5月上旬"), 1),
        MCQuestion("关于提前交货，经理担心什么问题？", listOf("产品质量", "运输", "价格", "付款"), 1),
        MCQuestion("客户愿意承担哪种运输方式的额外费用？", listOf("海运", "铁路", "空运", "公路"), 2)
    ),
    builder = listOf(
        BuilderQuestion("我们订购的1000台空调你们什么时候能___？", listOf("交货", "订货", "运输"), 0),
        BuilderQuestion("交货时间___到5月15号。（postpone delivery）", listOf("提前", "推迟", "保证"), 1),
        BuilderQuestion("您看分两批___怎么样？", listOf("交货", "订货", "运输"), 0),
        BuilderQuestion("运费由我们公司___。", listOf("承担", "增加", "节省"), 0)
    )
)

val Lesson6 = Lesson(
    id = "l6",
    colorHex = "#7A3E9C",
    num = "第六课 · Lesson 6",
    zh = "你们采用什么付款方式",
    en = "What Payment Terms Do You Use?",
    intro = "Discussing payment methods: L/C, D/P, T/T, and the pros and cons of each. Includes a dialogue on negotiating payment terms and a reading on settlement currency.",
    dialogues = listOf(
        DialogueScene(
            scene = "讨论付款方式",
            lines = listOf(
                DialogueLine("王经理", "既然贵公司接受了我们的还价，那么我们谈一谈付款方式吧。", "Since you've accepted our counter-offer, let's talk about payment terms."),
                DialogueLine("史密斯", "好的。通常你们采用什么付款方式？", "Sure. What payment terms do you usually use?"),
                DialogueLine("王经理", "我们一般只接受信用证。", "We generally only accept L/C."),
                DialogueLine("史密斯", "能不能破一次例，采用付款交单的方式？您知道，在银行开立信用证，我们必须交一笔保证金，这会影响我们的资金周转。", "Could you make an exception and use D/P? You know, opening an L/C requires a deposit, which affects our cash flow."),
                DialogueLine("王经理", "史密斯先生，很抱歉，货款数额很大的交易，我们都采用信用证付款，这次也不能例外。", "Mr. Smith, I'm sorry, but for large transactions we always use L/C, and this is no exception."),
                DialogueLine("史密斯", "考虑到这次我们的订单数额很大，贵公司能否通融一下，用信用证支付一半货款可以吗？本公司的信誉良好，从未延期付款。", "Considering the large order amount, could you be flexible? Pay half by L/C? Our reputation is good, we've never delayed payment."),
                DialogueLine("王经理", "这是我们初次合作，我们希望用信用证付款，在这个问题上我们无法做出让步。以后双方彼此都比较了解了，我们可以考虑其他付款方式。", "This is our first cooperation, we insist on L/C. We can't compromise on this. Later, when we know each other better, we can consider other terms."),
                DialogueLine("史密斯", "好吧，我们也只好同意了，希望以后贵公司可以考虑其他方式。下面我们谈谈一些细节问题好吧？", "Alright, we agree. I hope you'll consider other terms in the future. Now let's discuss details."),
                DialogueLine("王经理", "好的。贵公司必须在装运前30天开立以我方为受益人的信用证。", "OK. You must open an L/C in our favor 30 days before shipment."),
                DialogueLine("史密斯", "这个没有问题，我们会在7月1日以前向银行申请开立以你方为受益人的10万美元的信用证。信用证的有效期到什么时候？", "No problem. We'll apply for an L/C for $100,000 in your favor by July 1. What's the expiry date?"),
                DialogueLine("王经理", "有效期至少应该到装运后15天，也就是8月15号以后。", "The expiry should be at least 15 days after shipment, i.e., after August 15."),
                DialogueLine("史密斯", "好的，就这么定了，希望我们合作愉快。", "OK, settled. Hope we have a good cooperation."),
                DialogueLine("王经理", "我们双方都很有诚意，我们的首次合作一定会非常成功。", "We both are sincere; our first cooperation will surely be successful.")
            ),
            questions = listOf(
                "王经理的公司通常接受什么付款方式？",
                "史密斯先生为什么不想用信用证？",
                "最终他们采用什么付款方式？",
                "信用证的有效期到什么时候？",
                "第二段对话中，出口商为什么接受付款交单？"
            )
        ),
        DialogueScene(
            scene = "关于结算货币和定金",
            lines = listOf(
                DialogueLine("进口商", "我们这次交易用什么货币结算？", "What currency shall we use for settlement?"),
                DialogueLine("出口商", "最近人民币兑美元的汇率变动比较大，我建议用欧元结算，您看怎么样？", "The RMB/USD exchange rate has been volatile recently, I suggest using Euros, what do you think?"),
                DialogueLine("进口商", "我完全同意，最近美元一直在贬值，用欧元结算比较好。这次交易的货款数额不大，贵公司能否接受付款交单？", "I agree. The dollar has been depreciating, Euro is better. The amount is not large, could you accept D/P?"),
                DialogueLine("出口商", "我们通常只接受信用证付款，但考虑到贵公司是我们的老客户，多年来我们一直合作得非常愉快，这次我们可以接受付款交单。", "We usually only accept L/C, but considering you're a long-time customer with good cooperation, we can accept D/P this time."),
                DialogueLine("进口商", "太好了，您帮了我们公司的大忙。用信用证付款不但要付一笔手续费，而且还要交一大笔保证金，对我们这样的小企业来说影响太大了。", "Great, that helps us a lot. L/C not only has handling fees but also a large deposit, which is a big burden for a small company."),
                DialogueLine("出口商", "我们是老朋友了，相信您不会延期付款。按照我们公司的规定，付款交单要付30%的定金。", "We're old friends, I trust you won't delay payment. According to our rules, D/P requires a 30% deposit."),
                DialogueLine("进口商", "没问题，这笔定金用什么方式付款呢？", "No problem. How should we pay the deposit?"),
                DialogueLine("出口商", "最好是电汇，直接把钱汇到我们公司的账户上，又快又方便。", "Best to use T/T, directly to our account, fast and convenient."),
                DialogueLine("进口商", "好的，请告诉我贵公司的开户银行和账号，我们尽快办理电汇手续。", "OK, please tell me your bank and account number, we'll arrange T/T soon."),
                DialogueLine("出口商", "我们的开户行是中国工商银行北京分行，账号是6226-0202-0000-1466-114，户名是北京五星电器集团。", "Our bank is ICBC Beijing Branch, account 6226-0202-0000-1466-114, in the name of Beijing Wuxing Electronics."),
                DialogueLine("进口商", "我记下来了。一会儿我给您发个传真确认一下，以免出错。", "I've noted it. I'll send a fax to confirm to avoid errors."),
                DialogueLine("出口商", "好的，我们收到定金以后马上装运。", "OK, we'll ship immediately after receiving the deposit.")
            ),
            questions = listOf(
                "他们这次交易用什么货币结算？为什么不用美元结算？",
                "进口商建议采用哪种付款方式？为什么？",
                "出口商这次为什么愿意破例接受其他付款方式？",
                "进口商认为信用证付款有什么不便？",
                "对于付款交单，出口商有何要求？",
                "双方同意如何支付定金？",
                "要办理电汇手续需要哪些信息？"
            )
        )
    ),
    vocabGroups = listOf(
        VocabGroup(
            label = "付款方式",
            words = listOf(
                VocabWord("付款", "动", "to pay", "fù kuǎn"),
                VocabWord("信用证", "名", "letter of credit (L/C)", "xìn yòng zhèng"),
                VocabWord("破例", "动", "to make an exception", "pò lì"),
                VocabWord("付款交单", "名", "document against payment (D/P)", "fù kuǎn jiāo dān"),
                VocabWord("开立", "动", "to issue, open", "kāi lì"),
                VocabWord("保证金", "名", "guarantee money", "bǎo zhèng jīn"),
                VocabWord("资金周转", "名", "cash flow", "zī jīn zhōu zhuǎn"),
                VocabWord("货款", "名", "payment for goods", "huò kuǎn"),
                VocabWord("数额", "名", "amount", "shù é"),
                VocabWord("通融", "动", "to bend rules to accommodate", "tōng róng"),
                VocabWord("延期", "动", "to defer", "yán qī"),
                VocabWord("细节", "名", "detail", "xì jié"),
                VocabWord("受益人", "名", "beneficiary", "shòu yì rén"),
                VocabWord("诚意", "名", "sincerity", "chéng yì"),
                VocabWord("结算", "动", "to settle accounts", "jié suàn"),
                VocabWord("汇率", "名", "exchange rate", "huì lǜ"),
                VocabWord("贬值", "动", "to depreciate", "biǎn zhí"),
                VocabWord("按照", "介", "according to", "àn zhào"),
                VocabWord("定金", "名", "deposit", "dìng jīn"),
                VocabWord("电汇", "动", "telegraphic transfer (T/T)", "diàn huì"),
                VocabWord("账户", "名", "account", "zhàng hù"),
                VocabWord("确认", "动", "to confirm", "què rèn"),
                VocabWord("以免", "连", "lest", "yǐ miǎn")
            )
        )
    ),
    grammar = listOf(
        GrammarPoint(
            title = "Payment terms negotiation",
            body = "通常你们采用什么付款方式? 我们一般只接受信用证. 能不能破例…? 考虑到…, 我们… 通融一下. 我们希望用信用证付款, 在这个问题上无法让步.",
            examples = listOf(
                GrammarExample("通常你们采用什么付款方式？", "What payment terms do you usually use?"),
                GrammarExample("我们一般只接受信用证。", "We generally only accept L/C.")
            ),
            practice = listOf(
                GrammarPractice("mc", "通常你们采用什么___方式？（payment terms）", listOf("付款", "运输", "包装"), 0),
                GrammarPractice("mc", "我们一般只接受___。（Letter of Credit / L/C）", listOf("信用证", "电汇", "付款交单"), 0)
            )
        ),
        GrammarPoint(
            title = "L/C details: opening, beneficiary, expiry",
            body = "在装运前…天开立以我方/你方为受益人的信用证, 有效期到…",
            examples = listOf(
                GrammarExample("我们会在7月1日以前向银行申请开立以你方为受益人的10万美元的信用证。", "We will apply for an L/C for $100,000 in your favor by July 1."),
                GrammarExample("有效期至少应该到装运后15天。", "Expiry should be at least 15 days after shipment.")
            ),
            practice = listOf(
                GrammarPractice("mc", "我们会在7月1日以前向银行申请___以你方为受益人的信用证。", listOf("开立", "延期", "通融"), 0)
            )
        ),
        GrammarPoint(
            title = "Settlement currency and deposit",
            body = "用什么货币结算? 建议用…结算. 付款交单要付…%的定金. 电汇直接把钱汇到账户上.",
            examples = listOf(
                GrammarExample("我们这次交易用什么货币结算？", "What currency shall we use for settlement?"),
                GrammarExample("按照我们公司的规定，付款交单要付30%的定金。", "According to our rules, D/P requires a 30% deposit.")
            ),
            practice = listOf(
                GrammarPractice("mc", "按照我们公司的规定，付款交单要付30%的___。", listOf("定金", "汇率", "货款"), 0)
            )
        )
    ),
    fillParagraph = FillParagraph(
        text = "今天我和王经理谈了___方式的问题，他们通常只接受___。采用这种付款方式，银行___信用证要收一笔___，这会影响我们的资金___，而且我们的订单___很大，我们非常希望王经理能___一下，破一次例，采用别的付款方式，比如___，或者用信用证支付一半，我们公司___良好，从未___付款，但王经理说这是我们初次合作，不能接受我的建议，没办法我只好同意。我们说好在7月1日前我们公司向银行申请___以五星电器集团为___的10万美元的信用证，___到8月15号。这次交易我们双方都很有___，我相信我们的合作将非常成功。",
        blanks = listOf("付款", "信用证", "开立", "保证金", "周转", "数额", "通融", "付款交单", "信誉", "延期", "开立", "受益人", "有效期", "诚意")
    ),
    mc = listOf(
        MCQuestion("王经理的公司通常接受什么付款方式？", listOf("电汇", "付款交单", "信用证", "承兑交单"), 2),
        MCQuestion("史密斯先生为什么不想用信用证？", listOf("手续费高", "保证金占用资金", "手续复杂", "以上都是"), 3),
        MCQuestion("最终他们采用什么付款方式？", listOf("信用证", "付款交单", "电汇", "一半信用证一半付款交单"), 0),
        MCQuestion("信用证的有效期到什么时候？", listOf("装运前15天", "装运后15天", "7月1日", "8月15日"), 1),
        MCQuestion("第二段对话中，出口商为什么接受付款交单？", listOf("订单小", "对方是老客户", "汇率变动", "对方主动要求"), 1)
    ),
    builder = listOf(
        BuilderQuestion("通常你们采用什么___方式？（payment terms）", listOf("付款", "运输", "包装"), 0),
        BuilderQuestion("我们一般只接受___。（Letter of Credit / L/C）", listOf("信用证", "电汇", "付款交单"), 0),
        BuilderQuestion("我们会在7月1日以前向银行申请___以你方为受益人的信用证。", listOf("开立", "延期", "通融"), 0),
        BuilderQuestion("按照我们公司的规定，付款交单要付30%的___。", listOf("定金", "汇率", "货款"), 0)
    )
)

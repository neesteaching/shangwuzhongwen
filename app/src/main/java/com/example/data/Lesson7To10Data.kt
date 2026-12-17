package com.example.data

import com.example.data.model.*

val Lesson7 = Lesson(
    id = "l7",
    colorHex = "#2C5F9C",
    num = "第七课 · Lesson 7",
    zh = "你们打算怎么包装",
    en = "How Do You Plan to Pack?",
    intro = "Discussions on inner and outer packaging, materials, labeling, and the importance of proper packing for transportation and sales.",
    dialogues = listOf(
        DialogueScene(
            scene = "讨论包装",
            lines = listOf(
                DialogueLine("出口商", "李先生，对于产品的包装，您有什么意见吗？", "Mr. Li, do you have any comments on the product packing?"),
                DialogueLine("进口商", "昨天我看了内包装样品，觉得还需要改进。", "Yesterday I saw the inner packing sample, I think it needs improvement."),
                DialogueLine("出口商", "您比我们了解韩国消费者的心理和需要，我们很想听听您的意见。", "You understand Korean consumers' psychology and needs better than we do — we'd love to hear your thoughts."),
                DialogueLine("进口商", "我们希望在包装纸盒上印上具有中国民族特色的图案，这样能吸引消费者，有助于产品销售，另外颜色最好鲜艳一些。", "We'd like to print Chinese ethnic patterns on the paper boxes, which will attract consumers and boost sales; also brighter colors."),
                DialogueLine("出口商", "您的意见很好，我们会重新设计包装图案。", "Good suggestions — we'll redesign the packing design."),
                DialogueLine("进口商", "外包装方面你们打算怎么包装？使用什么包装箱？", "How about outer packing? What boxes will you use?"),
                DialogueLine("出口商", "外包装我们准备用硬纸板箱，一箱装一打。纸箱重量轻，搬运方便。", "We plan to use cartons, one dozen per carton. Cartons are light and easy to handle."),
                DialogueLine("进口商", "这样的外包装恐怕不太结实，不适合海运，是不是可以考虑使用木板箱呢？", "That might not be sturdy enough for sea freight. Could we consider wooden cases?"),
                DialogueLine("出口商", "使用木板箱包装费将大大增加。您放心吧，我们的产品出口到多个国家，用的都是纸箱，从来没有出过问题，必要的时候我们会用包装带加固纸箱。", "Wooden cases would increase costs significantly. Rest assured, we export to many countries using cartons and never had issues. We'll reinforce with straps when needed."),
                DialogueLine("进口商", "如果是这样，我就放心了。纸箱上请用中文和韩文标明\"小心轻放\"的字样，另外请标明品名、数量、毛重和净重。", "In that case, I'm relieved. Please mark \"Handle with care\" in Chinese and Korean on the cartons, also product name, quantity, gross and net weight."),
                DialogueLine("出口商", "我们会按照贵公司的要求去做，请您放心。", "We'll follow your requirements, please rest assured."),
                DialogueLine("进口商", "非常感谢，一定要保证包装质量。", "Thank you very much, please ensure packing quality.")
            ),
            questions = listOf(
                "进口商对内包装有什么建议？",
                "出口商最初计划用什么外包装？",
                "进口商担心外包装什么？",
                "出口商如何解决结实问题？",
                "外包装上要求标明哪些字样？"
            )
        )
    ),
    vocabGroups = listOf(
        VocabGroup(
            label = "包装与材料",
            words = listOf(
                VocabWord("包装", "动/名", "to pack; packing", "bāo zhuāng"),
                VocabWord("内包装", "名", "inner packing", "nèi bāo zhuāng"),
                VocabWord("改进", "动", "to improve", "gǎi jìn"),
                VocabWord("具有", "动", "to have, possess", "jù yǒu"),
                VocabWord("特色", "名", "characteristic", "tè sè"),
                VocabWord("图案", "名", "pattern", "tú àn"),
                VocabWord("有助于", "动", "to contribute to", "yǒu zhù yú"),
                VocabWord("外包装", "名", "outer packing", "wài bāo zhuāng"),
                VocabWord("硬纸板箱", "名", "carton", "yìng zhǐ bǎn xiāng"),
                VocabWord("木板箱", "名", "wooden case", "mù bǎn xiāng"),
                VocabWord("包装带", "名", "packing strap", "bāo zhuāng dài"),
                VocabWord("加固", "动", "to reinforce", "jiā gù"),
                VocabWord("字样", "名", "printed words", "zì yàng"),
                VocabWord("毛重", "名", "gross weight", "máo zhòng"),
                VocabWord("净重", "名", "net weight", "jìng zhòng"),
                VocabWord("防震", "形", "shockproof", "fáng zhèn"),
                VocabWord("防潮", "形", "moisture-proof", "fáng cháo")
            )
        )
    ),
    grammar = listOf(
        GrammarPoint(
            title = "Asking about packing",
            body = "你们打算怎么包装? 使用什么包装箱? 贵公司对包装有什么要求? 内/外包装用…, 一箱装…",
            examples = listOf(
                GrammarExample("你们打算怎么包装？", "How do you plan to pack?"),
                GrammarExample("外包装我们准备用硬纸板箱，一箱装一打。", "We'll use cartons, one dozen per carton.")
            ),
            practice = listOf(
                GrammarPractice("mc", "你们打算怎么___？（pack the goods）", listOf("包装", "运输", "付款"), 0),
                GrammarPractice("mc", "外包装我们准备用___，一箱装一打。（carton / cardboard box）", listOf("木板箱", "硬纸板箱", "塑料袋"), 1)
            )
        ),
        GrammarPoint(
            title = "Suggesting packing design",
            body = "印上…图案, 颜色…, 有助于销售. 标明\"小心轻放\"字样, 标明品名、数量、重量.",
            examples = listOf(
                GrammarExample("我们希望在包装纸盒上印上具有中国民族特色的图案。", "We'd like to print Chinese ethnic patterns on the paper boxes."),
                GrammarExample("纸箱上请用中文和韩文标明\"小心轻放\"的字样。", "Please mark \"Handle with care\" in Chinese and Korean.")
            ),
            practice = listOf(
                GrammarPractice("mc", "纸箱上请用中文和韩文标明\"___\"的字样。（Handle with care）", listOf("小心轻放", "防震", "防潮"), 0)
            )
        ),
        GrammarPoint(
            title = "Expressing concerns and reassurance",
            body = "这样的外包装恐怕…; 您放心吧, …从来没出过问题.",
            examples = listOf(
                GrammarExample("这样的外包装恐怕不太结实，不适合海运。", "This outer packing might not be sturdy enough for sea freight."),
                GrammarExample("您放心吧，我们的产品出口到多个国家，用的都是纸箱，从来没有出过问题。", "Rest assured, we export to many countries using cartons and never had issues.")
            ),
            practice = listOf(
                GrammarPractice("mc", "这样的外包装恐怕___。（might not be sturdy enough）", listOf("不太结实", "很合适", "很便宜"), 0),
                GrammarPractice("mc", "您放心吧，我们的产品出口到多个国家，用的都是纸箱，从来没有出过___。", listOf("问题", "包装", "加固"), 0)
            )
        )
    ),
    fillParagraph = FillParagraph(
        text = "这次往韩国出口的茶具，根据客户的意见___了包装。内包装上印上了___民族特色的___，客户说这样___销售，另外，颜色也更加___了。外包装使用的材料是___，一箱装___，非常轻便，为了使包装更加结实，我们用包装带___。客户还要求我们在纸箱上写上毛重和___以及\"小心轻放\"的___。",
        blanks = listOf("改进", "具有", "图案", "有助于", "鲜艳", "硬纸板箱", "一打", "加固", "净重", "字样")
    ),
    mc = listOf(
        MCQuestion("进口商对内包装有什么建议？", listOf("印上中国特色图案", "颜色鲜艳", "两者都是", "两者都不是"), 2),
        MCQuestion("出口商最初计划用什么外包装？", listOf("木板箱", "硬纸板箱", "塑料袋", "铁箱"), 1),
        MCQuestion("进口商担心外包装什么？", listOf("重量", "结实程度", "价格", "颜色"), 1),
        MCQuestion("出口商如何解决结实问题？", listOf("改用木板箱", "用包装带加固", "增加厚度", "换材料"), 1),
        MCQuestion("外包装上要求标明哪些字样？", listOf("小心轻放", "品名、数量、重量", "两者都是", "两者都不是"), 2)
    ),
    builder = listOf(
        BuilderQuestion("你们打算怎么___？（pack the goods）", listOf("包装", "运输", "付款"), 0),
        BuilderQuestion("外包装我们准备用___，一箱装一打。（carton）", listOf("木板箱", "硬纸板箱", "塑料袋"), 1),
        BuilderQuestion("纸箱上请用中文和韩文标明\"___\"的字样。（Handle with care）", listOf("小心轻放", "防震", "防潮"), 0),
        BuilderQuestion("为了使包装更加结实，我们用包装带___。", listOf("加固", "改进", "具有"), 0)
    )
)

val Lesson8 = Lesson(
    id = "l8",
    colorHex = "#9C7A2E",
    num = "第八课 · Lesson 8",
    zh = "我们想做贵公司的独家代理",
    en = "We Want to Be Your Sole Agent",
    intro = "Negotiating sole agency: territory, terms, commission, and sales targets. Includes a reading on types of agents.",
    dialogues = listOf(
        DialogueScene(
            scene = "讨论独家代理",
            lines = listOf(
                DialogueLine("王经理", "史密斯先生，我们正在找一家公司做本公司在北美市场的独家代理，不知道贵公司有没有兴趣？", "Mr. Smith, we're looking for a sole agent for the North American market. Are you interested?"),
                DialogueLine("史密斯", "当然，我们对此很感兴趣，不过我想了解一些具体情况，比如代理条件、代理期限和地区、佣金比例等。", "Certainly, we're very interested. But I'd like to know details: terms, duration, territory, commission rate, etc."),
                DialogueLine("王经理", "贵公司作为本公司在北美市场的独家代理，不能再销售其他公司的同类产品，而且除了北美市场，贵公司不能把产品销售到其他地区。", "As our sole agent for North America, you cannot sell similar products from other companies, and you cannot sell our products outside North America."),
                DialogueLine("史密斯", "这个我很清楚。如果北美市场的客户直接向贵公司订货，你们将怎么处理？", "I understand that. If customers in North America order directly from you, how will you handle that?"),
                DialogueLine("王经理", "如果他们和本公司直接交易，我们会照样付给贵公司佣金。", "If they deal directly with us, we'll still pay you commission as usual."),
                DialogueLine("史密斯", "这个规定很合理。那么佣金呢，我们可以拿到多少佣金？", "That's fair. What about commission? How much can we get?"),
                DialogueLine("王经理", "佣金是销售额的6%，我们世界各地的独家代理的佣金率是统一的。", "Commission is 6% of sales, uniform for all our sole agents worldwide."),
                DialogueLine("史密斯", "6%有点低，我们的客户不了解你们的产品，要推销贵公司的产品，这需要很大一笔广告费。", "6% is a bit low. Our clients don't know your products — promoting them requires a significant advertising budget."),
                DialogueLine("王经理", "广告费和其他推销费用双方各承担一半怎么样？", "How about we share advertising and other promotion costs 50-50?"),
                DialogueLine("史密斯", "我同意您的提议。", "I agree with your proposal."),
                DialogueLine("王经理", "我们谈得很顺利，如果没有问题，我们将与贵公司签订一份为期三年的独家代理协议。", "We're making good progress. If no issues, we'll sign a three-year sole agency agreement."),
                DialogueLine("史密斯", "我们商量一下，尽快给您答复。", "We'll discuss internally and get back to you soon.")
            ),
            questions = listOf(
                "王经理找史密斯谈什么？",
                "作为独家代理，不能销售什么？",
                "如果北美客户直接向王经理公司订货，代理能拿到佣金吗？",
                "佣金率是多少？",
                "第二段对话中，杨乐最终同意的年销售计划是什么？"
            )
        ),
        DialogueScene(
            scene = "进一步谈判代理条件",
            lines = listOf(
                DialogueLine("杨乐", "李经理您好，我们想做贵公司在中国广东地区的独家代理，不知道是否可以？", "Manager Li, we'd like to be your sole agent for Guangdong province in China. Is that possible?"),
                DialogueLine("李容时", "杨主任，贵公司愿意做我们的代理我们非常荣幸。不过我们已经和几家公司签订了代理协议，恐怕不能委任贵公司做独家代理。", "Director Yang, we're honored. However, we've already signed agency agreements with several companies, so we can't appoint you as sole agent."),
                DialogueLine("杨乐", "那真是太遗憾了，我们公司有很好的家电销售网络，和批发商、零售商的关系非常好，与我们合作，一定能大大提高贵公司产品的销量。", "That's a pity. Our company has a strong appliance sales network with good relationships with wholesalers and retailers — cooperating with us would boost your sales."),
                DialogueLine("李容时", "我们新研发的节能冰箱年底上市，我们可以把这种新产品的独家代理权给你们，不知道贵公司是否感兴趣？", "Our new energy-saving fridge launches at year-end. We can give you the sole agency rights for this new product — are you interested?"),
                DialogueLine("杨乐", "是全国的独家代理权吗？", "Is it for the whole country?"),
                DialogueLine("李容时", "不是，是广东地区的独家代理权，如果销售业绩好，可以考虑委任贵公司做全国独家代理。我想了解一下贵公司的销售计划。", "No, only Guangdong. If sales are good, we can consider nationwide agency. What's your sales plan?"),
                DialogueLine("杨乐", "我们计划每年销售两万台。", "We plan to sell 20,000 units per year."),
                DialogueLine("李容时", "作为一个地区的独家代理，每年销售两万台少了点，翻一番——四万台，怎么样？", "For a regional sole agent, 20,000 is a bit low — double it to 40,000, how about that?"),
                DialogueLine("杨乐", "消费者接受新产品需要一段时间，我建议我们签订一份为期两年的代理协议，第一年销量为两万台，第二年四万台，您觉得怎么样？", "Consumers need time to accept new products. I suggest a two-year agreement: 20,000 in year one, 40,000 in year two, what do you think?"),
                DialogueLine("李容时", "这个建议很好。我们给代理商的佣金率是8%，如果贵公司的年销量超过三万台，可以把佣金率提高两个百分点。", "Good suggestion. Our commission rate is 8%; if annual sales exceed 30,000, we'll increase commission by 2 percentage points."),
                DialogueLine("杨乐", "我完全同意。贵公司对代理还有什么要求？", "I fully agree. Any other requirements?"),
                DialogueLine("李容时", "根据我们公司的规定，代理商必须每个季度向我们提交一份市场报告。", "According to our rules, agents must submit a quarterly market report."),
                DialogueLine("杨乐", "这个没有问题。", "No problem."),
                DialogueLine("李容时", "希望我们合作愉快！", "Hope we cooperate happily!")
            ),
            questions = listOf(
                "杨乐有什么要求？",
                "李容时答应了杨乐的要求吗？为什么？",
                "在销售方面，杨乐的公司有什么优势？",
                "李容时承诺把什么产品在什么地区的独家代理权给杨乐的公司？",
                "在什么条件下，杨乐的公司可以成为全国独家代理？",
                "按照杨乐的计划，他们的年销售量是多少？",
                "李容时认为杨乐的销售计划怎么样？他希望年销售量是多少？",
                "杨乐新的销售计划是什么？",
                "作为代理商，杨乐的公司可以拿到多少佣金？佣金率是固定不变的吗？",
                "作为代理商，杨乐的公司还有什么义务？"
            )
        )
    ),
    vocabGroups = listOf(
        VocabGroup(
            label = "独家代理",
            words = listOf(
                VocabWord("独家代理", "名", "sole agent/agency", "dú jiā dài lǐ"),
                VocabWord("期限", "名", "term", "qī xiàn"),
                VocabWord("照样", "副", "as usual", "zhào yàng"),
                VocabWord("佣金", "名", "commission", "yòng jīn"),
                VocabWord("佣金率", "名", "commission rate", "yòng jīn lǜ"),
                VocabWord("统一", "形", "unified", "tǒng yī"),
                VocabWord("提议", "名", "proposal", "tí yì"),
                VocabWord("签订", "动", "to sign", "qiān dìng"),
                VocabWord("为期", "动", "to serve as the date (for a period)", "wéi qī"),
                VocabWord("协议", "名", "agreement", "xié yì"),
                VocabWord("委任", "动", "to appoint", "wěi rèn"),
                VocabWord("网络", "名", "network", "wǎng luò"),
                VocabWord("批发商", "名", "wholesaler", "pī fā shāng"),
                VocabWord("零售商", "名", "retailer", "líng shòu shāng"),
                VocabWord("代理权", "名", "right of agency", "dài lǐ quán"),
                VocabWord("业绩", "名", "business achievement", "yè jì"),
                VocabWord("番", "量", "one time (multiplier)", "fān"),
                VocabWord("百分点", "名", "percentage point", "bǎi fēn diǎn"),
                VocabWord("提交", "动", "to submit", "tí jiāo")
            )
        )
    ),
    grammar = listOf(
        GrammarPoint(
            title = "Seeking agency",
            body = "我们想做贵公司在…的独家代理，不知道是否可以? 希望贵公司能把…的独家代理权给我们.",
            examples = listOf(
                GrammarExample("我们想做贵公司在中国广东地区的独家代理，不知道是否可以？", "We'd like to be your sole agent in Guangdong, is that possible?")
            ),
            practice = listOf(
                GrammarPractice("mc", "我们想做贵公司在广东的___。", listOf("独家代理", "价格战", "促销"), 0)
            )
        ),
        GrammarPoint(
            title = "Agency terms",
            body = "作为独家代理，不能再销售其他公司的同类产品，不能把产品销售到其他地区。如果客户直接订货，照样付佣金。佣金是销售额的…%.",
            examples = listOf(
                GrammarExample("贵公司作为本公司在北美市场的独家代理，不能再销售其他公司的同类产品。", "As our sole agent in North America, you cannot sell similar products from other companies.")
            ),
            practice = listOf(
                GrammarPractice("mc", "世界各地独家代理的佣金率是___的。（uniform）", listOf("统一", "延期", "破损"), 0)
            )
        ),
        GrammarPoint(
            title = "Sales targets and commission",
            body = "每年至少销售…台；如果年销量超过…，佣金率提高…个百分点。代理商必须每季度提交市场报告。",
            examples = listOf(
                GrammarExample("如果贵公司的年销量超过三万台，可以把佣金率提高两个百分点。", "If annual sales exceed 30,000 units, we'll increase commission rate by 2 percentage points.")
            ),
            practice = listOf(
                GrammarPractice("mc", "如果年销量超过三万台，佣金率提高两个___。", listOf("百分点", "百分比", "价格"), 0),
                GrammarPractice("mc", "代理商必须每季度提交一份市场___。", listOf("报告", "订单", "报价"), 0)
            )
        )
    ),
    fillParagraph = FillParagraph(
        text = "杨主任的公司想做本公司在广东的___，可是我们已经和几家公司签订了___，不能答应他们的要求。我们打算把新产品节能冰箱的独家___给他们，他们公司和___、零售商的关系不错，有很好的销售___，一定可以提高产品的销量。代理协议的___是两年，佣金率是8%，如果年销量___三万台，佣金率将提高两个___。",
        blanks = listOf("独家代理", "代理协议", "代理权", "批发商", "网络", "期限", "超过", "百分点")
    ),
    mc = listOf(
        MCQuestion("王经理找史密斯谈什么？", listOf("独家代理", "价格", "运输", "付款"), 0),
        MCQuestion("作为独家代理，不能销售什么？", listOf("其他公司的同类产品", "本公司的其他产品", "任何产品", "没有限制"), 0),
        MCQuestion("如果北美客户直接向王经理公司订货，代理能拿到佣金吗？", listOf("能", "不能", "看情况", "不一定"), 0),
        MCQuestion("佣金率是多少？", listOf("5%", "6%", "8%", "10%"), 1),
        MCQuestion("第二段对话中，杨乐最终同意的年销售计划是什么？", listOf("两万台", "四万台", "第一年两万，第二年四万", "第一年四万，第二年两万"), 2)
    ),
    builder = listOf(
        BuilderQuestion("我们想做贵公司在广东的___。", listOf("独家代理", "价格战", "促销"), 0),
        BuilderQuestion("世界各地独家代理的佣金率是___的。（uniform）", listOf("统一", "延期", "破损"), 0),
        BuilderQuestion("如果年销量超过三万台，佣金率提高两个___。", listOf("百分点", "百分比", "价格"), 0),
        BuilderQuestion("代理商必须每季度提交一份市场___。", listOf("报告", "订单", "报价"), 0)
    )
)

val Lesson9 = Lesson(
    id = "l9",
    colorHex = "#B26A2E",
    num = "第九课 · Lesson 9",
    zh = "我们什么时候签合同",
    en = "When Do We Sign the Contract?",
    intro = "Reviewing and modifying a contract draft, signing procedures, and clauses on performance and dispute resolution.",
    dialogues = listOf(
        DialogueScene(
            scene = "审查合同草案",
            lines = listOf(
                DialogueLine("王经理", "史密斯先生，非常高兴，我们双方在付款方式、包装、保险几个问题上都达成了一致。", "Mr. Smith, I'm very glad we've reached agreement on payment, packing, and insurance."),
                DialogueLine("史密斯", "是啊，我也很高兴。这是我们双方首次合作，虽然开始在一些问题上存在分歧，但我们双方都很有诚意，最终达成了一致意见。", "Yes, I'm pleased too. This is our first cooperation — though we had differences initially, we were both sincere and reached consensus."),
                DialogueLine("王经理", "这是我们公司草拟的一份合同草案，请您过目，如果您有什么意见请告诉我们以便修改。", "This is a draft contract we've prepared. Please review it; if you have comments, let us know so we can revise."),
                DialogueLine("史密斯", "你们效率够高的，这么快就把合同草案写好了。合同有英文的吗？", "You're efficient — you've drafted it so quickly. Is there an English version?"),
                DialogueLine("王经理", "有，合同一式两份，中文、英文的文本都有，您都检查一下，看有没有问题。", "Yes, there are two copies each in Chinese and English. Please check both for any issues."),
                DialogueLine("史密斯", "我们把合同的每一个条款都认真检查一下，您觉得怎么样？", "Let's go through every clause carefully, what do you think?"),
                DialogueLine("王经理", "我完全同意。", "I fully agree."),
                DialogueLine("史密斯", "前面的条款都没有问题，不过装运日期这一条我有点意见。", "All previous clauses are fine, but I have a comment on the shipment date clause."),
                DialogueLine("王经理", "您请说。", "Please go ahead."),
                DialogueLine("史密斯", "合同草案上说\"收到信用证后尽快装运\"，如果改成\"收到信用证后7日内装运\"是不是更明确一些？", "The draft says \"ship as soon as L/C is received.\" Wouldn't it be clearer to say \"ship within 7 days of receiving L/C\"?"),
                DialogueLine("王经理", "您的意见提得很好，我们一定修改。您觉得还有什么地方需要修改？", "Good point — we'll revise. Any other changes?"),
                DialogueLine("史密斯", "我觉得在合同最后应该再加一条：本合同自签订之日起生效。您觉得怎么样？", "I think we should add a clause: \"This contract takes effect upon signing.\" What do you think?"),
                DialogueLine("王经理", "这一条很重要，我们忘了写进去了，稍后会加上。", "That's important, we forgot it. We'll add it shortly.")
            ),
            questions = listOf(
                "双方在哪些问题上达成了一致？",
                "史密斯先生对哪个条款有意见？",
                "史密斯建议如何修改装运日期？",
                "史密斯希望添加什么条款？",
                "他们如何签订合同？"
            )
        ),
        DialogueScene(
            scene = "签订合同",
            lines = listOf(
                DialogueLine("王经理", "史密斯先生，这是修改过的合同草案，请您过目，看看还有没有要修改的地方。", "Mr. Smith, here is the revised draft. Please review to see if any further changes are needed."),
                DialogueLine("史密斯", "你们做得很好，辛苦了！我看没什么要修改的了。", "You've done a great job! I think it's fine."),
                DialogueLine("王经理", "既然如此，我们什么时候签合同呢？", "In that case, when shall we sign?"),
                DialogueLine("史密斯", "越快越好，这个周末我就要回国了，王总出差回来了吗？", "As soon as possible — I'm returning home this weekend. Has General Manager Wang returned from his business trip?"),
                DialogueLine("王经理", "王总下周才能回来，您看这样好吗？您先在合同上签字，等王总签完字，我用特快专递给贵公司寄过去。", "He'll be back next week. How about this: you sign first, then I'll send the contract by EMS after he signs?"),
                DialogueLine("史密斯", "这个主意不错，就这么办吧。", "Good idea, let's do that."),
                DialogueLine("王经理", "我们的合同有中文和英文两个版本，都是一式两份，请您在这儿签字。", "We have Chinese and English versions, each in duplicate. Please sign here."),
                DialogueLine("史密斯", "（签字）很高兴能和贵公司合作，我们的谈判很顺利，希望合同履行起来也很顺利。", "(Signs) I'm happy to cooperate with you. Our negotiations went smoothly — hope the contract execution will be smooth too."),
                DialogueLine("王经理", "我相信只要按照合同规定的内容去做，我们的合作一定成功。", "I believe if we follow the contract terms, our cooperation will be successful."),
                DialogueLine("史密斯", "您说得很对，还有一点，虽然合同规定如果一方违约另外一方有权取消合同，但我希望我们能协商解决争议。", "You're right. One more thing: though the contract says a party can cancel if the other defaults, I hope we can resolve disputes through negotiation."),
                DialogueLine("王经理", "我也是这么想的，如果履行合同的时候出现争议，我们应该通过友好协商解决。", "I think so too. If disputes arise during execution, we should resolve them amicably."),
                DialogueLine("史密斯", "中国有句话叫\"和气生财\"，只要我们保持良好的合作关系，生意一定越做越大。", "There's a Chinese saying: \"Harmony brings wealth.\" If we maintain good cooperation, our business will grow.")
            ),
            questions = listOf(
                "王经理给史密斯先生看什么文件？",
                "史密斯先生有什么修改意见？",
                "史密斯先生希望什么时候签合同？",
                "王经理的公司这周能签合同吗？为什么？",
                "王经理建议怎么做？",
                "履行合同时，如果一方违约，按照合同规定应该怎么做？史密斯先生建议怎么做？"
            )
        )
    ),
    vocabGroups = listOf(
        VocabGroup(
            label = "合同",
            words = listOf(
                VocabWord("达成", "动", "to reach (agreement)", "dá chéng"),
                VocabWord("一致", "形", "consistent, unanimous", "yī zhì"),
                VocabWord("分歧", "名", "disagreement", "fēn qí"),
                VocabWord("草拟", "动", "to draft", "cǎo nǐ"),
                VocabWord("合同", "名", "contract", "hé tong"),
                VocabWord("草案", "名", "draft", "cǎo àn"),
                VocabWord("过目", "动", "to look over", "guò mù"),
                VocabWord("以便", "连", "in order to", "yǐ biàn"),
                VocabWord("修改", "动", "to revise", "xiū gǎi"),
                VocabWord("效率", "名", "efficiency", "xiào lǜ"),
                VocabWord("一式两份", "短语", "in duplicate", "yī shì liǎng fèn"),
                VocabWord("条款", "名", "clause", "tiáo kuǎn"),
                VocabWord("生效", "动", "to take effect", "shēng xiào"),
                VocabWord("特快专递", "名", "EMS", "tè kuài zhuān dì"),
                VocabWord("版本", "名", "version", "bǎn běn"),
                VocabWord("谈判", "动", "to negotiate", "tán pàn"),
                VocabWord("履行", "动", "to perform, execute", "lǚ xíng"),
                VocabWord("违约", "动", "to break a contract", "wéi yuē"),
                VocabWord("协商", "动", "to discuss, consult", "xié shāng"),
                VocabWord("争议", "名", "dispute", "zhēng yì"),
                VocabWord("和气生财", "短语", "Harmony brings wealth", "hé qì shēng cái")
            )
        )
    ),
    grammar = listOf(
        GrammarPoint(
            title = "Reviewing and modifying a contract",
            body = "这是我们草拟的合同草案，请您过目。如果您有什么意见请告诉我们以便修改。把每一个条款都认真检查一下。…这一条我有点意见，如果改成…是不是更明确一些？我觉得应该再加一条：…",
            examples = listOf(
                GrammarExample("这是我们公司草拟的一份合同草案，请您过目。", "This is a draft contract we've prepared, please review."),
                GrammarExample("装运日期这一条我有点意见。", "I have a comment on the shipment date clause.")
            ),
            practice = listOf(
                GrammarPractice("mc", "这是我们公司草拟的一份合同___，请您过目。", listOf("草案", "协议", "订单"), 0),
                GrammarPractice("mc", "如果改成\"收到信用证后7日内装运\"是不是更___一些？", listOf("明确", "合理", "统一"), 0)
            )
        ),
        GrammarPoint(
            title = "Signing and execution",
            body = "我们什么时候签合同？您先签字，等…签完字，我用特快专递寄过去。合同有中文和英文两个版本，都是一式两份。只要按照合同规定的内容去做，合作一定成功。如果出现争议，应通过友好协商解决。",
            examples = listOf(
                GrammarExample("请您在这儿签字。", "Please sign here."),
                GrammarExample("如果履行合同的时候出现争议，我们应该通过友好协商解决。", "If disputes arise during execution, we should resolve them amicably.")
            ),
            practice = listOf(
                GrammarPractice("mc", "本合同自签订之日起___。", listOf("生效", "履行", "修改"), 0)
            )
        )
    ),
    fillParagraph = FillParagraph(
        text = "我们和美国国际贸易公司开始谈判的时候，存在一些___，但是双方都很有___，所以最后我们在所有问题上都达成了___。今天我们___了一份合同___，请史密斯先生提意见。他每个___都认真检查了一遍，提了两条意见：一是要修改装运日期，二是___一条\"本合同自签订之日起___\"。他说得很有道理，我们按照他的话___了草案。",
        blanks = listOf("分歧", "诚意", "一致", "草拟", "草案", "条款", "加上", "生效", "修改")
    ),
    mc = listOf(
        MCQuestion("双方在哪些问题上达成了一致？", listOf("付款方式、包装、保险", "装运日期", "佣金", "代理期限"), 0),
        MCQuestion("史密斯先生对哪个条款有意见？", listOf("付款方式", "包装", "装运日期", "保险"), 2),
        MCQuestion("史密斯建议如何修改装运日期？", listOf("改为收到信用证后7日内装运", "改为收到信用证后尽快装运", "改为装运前30天", "改为装运后15天"), 0),
        MCQuestion("史密斯希望添加什么条款？", listOf("本合同自签订之日起生效", "违约责任", "仲裁条款", "争议解决"), 0),
        MCQuestion("他们如何签订合同？", listOf("当面签署", "一方先签然后邮寄", "传真签署", "电子邮件签署"), 1)
    ),
    builder = listOf(
        BuilderQuestion("这是我们公司草拟的一份合同___，请您过目。", listOf("草案", "协议", "订单"), 0),
        BuilderQuestion("装运日期这一条我有点___。", listOf("意见", "分歧", "一致"), 0),
        BuilderQuestion("如果改成\"收到信用证后7日内装运\"是不是更___一些？", listOf("明确", "合理", "统一"), 0),
        BuilderQuestion("本合同自签订之日起___。", listOf("生效", "履行", "修改"), 0)
    )
)

val Lesson10 = Lesson(
    id = "l10",
    colorHex = "#B26A2E",
    num = "第十课 · Lesson 10",
    zh = "我们向贵公司索赔50000美元",
    en = "We Claim $50,000 from You",
    intro = "Handling claims: filing a claim due to damage, investigating responsibility, and settling or rejecting claims. Includes a letter and dialogue on claim settlement.",
    dialogues = listOf(
        DialogueScene(
            scene = "索赔电话",
            lines = listOf(
                DialogueLine("史密斯", "王经理，贵公司发来的货我们已经收到了，有个坏消息要告诉您，收到的货物中有50台冰箱严重损坏。", "Manager Wang, we've received the goods. Bad news: 50 refrigerators are severely damaged."),
                DialogueLine("王经理", "怎么会这样呢？我们的出口商品在装运前都经过严格的检查。", "How could that happen? Our export goods are strictly inspected before shipment."),
                DialogueLine("史密斯", "检测报告说是由于包装质量太差，包装破损造成货物损坏。", "The inspection report says the damage was caused by poor packing quality — the packing broke."),
                DialogueLine("王经理", "我对出现这样的情况感到非常遗憾。", "I'm very sorry to hear that."),
                DialogueLine("史密斯", "这50台冰箱已经无法销售，我们向贵公司索赔50000美元。", "These 50 fridges are unsellable. We claim $50,000 from you."),
                DialogueLine("王经理", "我们的包装符合合同规定，正常情况下应该没有问题，是不是在运输过程中损坏的？贵公司应该向保险公司索赔。", "Our packing meets contract requirements and should be fine under normal conditions. Could it have been damaged during transport? You should claim from the insurance company."),
                DialogueLine("史密斯", "合同规定这批货物的包装必须加固，但不知道什么原因这50台没有加固，我们有权利根据合同向贵公司索赔。", "The contract stipulates the packing must be reinforced, but these 50 weren't — we have the right to claim from you per contract."),
                DialogueLine("王经理", "真不敢相信会出现这样的事情，请您把检测报告传真给我，我们一定会认真调查。", "I can't believe this happened. Please fax me the inspection report; we'll investigate thoroughly."),
                DialogueLine("史密斯", "好！我们马上把索赔值和检测报告发给您，请查收。", "OK, we'll send the claim details and report to you right away."),
                DialogueLine("王经理", "如果情况属实，我们将按照合同赔偿贵公司的一切损失。", "If the situation is confirmed, we'll compensate all your losses per contract."),
                DialogueLine("史密斯", "希望贵公司能尽快提出解决办法。", "We hope you can propose a solution soon."),
                DialogueLine("王经理", "您放心，我们会马上调查，希望这件不愉快的事件不要影响我们以后的合作。", "Rest assured, we'll investigate immediately. I hope this unpleasant incident won't affect our future cooperation."),
                DialogueLine("史密斯", "我也是这么想的，希望我们以后的合作顺利。", "I think so too. Hope our future cooperation goes smoothly.")
            ),
            questions = listOf(
                "史密斯先生索赔多少？",
                "损坏的原因是什么？",
                "王经理一开始认为应向谁索赔？",
                "第二段对话中，出口商如何解决发错的纯棉衬衣？",
                "进口商最终接受纯棉衬衣的条件是什么？"
            )
        ),
        DialogueScene(
            scene = "接受索赔",
            lines = listOf(
                DialogueLine("进口商", "陈经理，我们向贵公司订购了5000件真丝衬衣，而收到的货中有一半是纯棉的，不是真丝的，给我们公司造成了很大的损失。", "Manager Chen, we ordered 5000 silk shirts, but half of the received goods are cotton, not silk, causing us big losses."),
                DialogueLine("出口商", "我们已经收到你们发来的索赔信了，经过调查是我们公司的工作人员工作出现了失误，我们对贵公司所受的损失深表歉意。", "We've received your claim letter. Investigation shows it was our staff's error. We deeply apologize for the loss."),
                DialogueLine("进口商", "现在责任已经很清楚了，我们向贵公司索赔5000美元。", "The responsibility is clear. We claim $5,000 from you."),
                DialogueLine("出口商", "我们接受贵公司的索赔要求，赔偿5000美元，这笔钱将用电汇汇到你们的账户上。", "We accept your claim and will wire $5,000 to your account by T/T."),
                DialogueLine("进口商", "我们订购了5000件只收到了2500件，贵公司打算怎么解决？", "We ordered 5000 but only received 2500. How will you resolve that?"),
                DialogueLine("出口商", "我们有现货，下周一装运2500件发给你们，运费和保险费由我们承担。", "We have stock. We'll ship 2500 next Monday, freight and insurance borne by us."),
                DialogueLine("进口商", "谢谢贵公司的合作。另外，这批发错的纯棉衬衣，贵公司打算怎么处理？", "Thanks for your cooperation. Also, what about the wrongly shipped cotton shirts?"),
                DialogueLine("出口商", "这批衬衣质量很好，我们愿意以优惠的价格卖给你们，怎么样？", "They are good quality — we'd like to sell them to you at a discount, how about that?"),
                DialogueLine("进口商", "如果能给我们打7折的话，我们愿意接受，这样贵公司也能省下一笔运费。", "If you give us a 30% discount, we'll accept; that way you also save on return freight."),
                DialogueLine("出口商", "那就这么定了。", "It's settled."),
                DialogueLine("进口商", "问题很快就解决了，希望不要再发生类似的事情。", "Problem resolved quickly, hope similar things don't happen again."),
                DialogueLine("出口商", "放心好了，我保证以后不会再发生这种不愉快的事情。", "Don't worry, I guarantee this kind of unpleasantness won't happen again.")
            ),
            questions = listOf(
                "进口商订购了什么产品？出了什么问题？",
                "出现问题的原因是什么？",
                "进口商想如何解决这个问题？出口商同意吗？",
                "对于另外2500件真丝衬衣，出口商计划什么时候装运？费用由谁承担？",
                "根据谈判结果，他们怎么处理发错的纯棉衬衣？"
            )
        )
    ),
    vocabGroups = listOf(
        VocabGroup(
            label = "索赔",
            words = listOf(
                VocabWord("严重", "形", "serious", "yán zhòng"),
                VocabWord("检测", "动", "to test, inspect", "jiǎn cè"),
                VocabWord("破损", "动", "to damage", "pò sǔn"),
                VocabWord("索赔", "动", "to claim compensation", "suǒ péi"),
                VocabWord("符合", "动", "to tally with", "fú hé"),
                VocabWord("过程", "名", "process", "guò chéng"),
                VocabWord("调查", "动", "to investigate", "diào chá"),
                VocabWord("属实", "动", "to be true", "shǔ shí"),
                VocabWord("真丝", "名", "natural silk", "zhēn sī"),
                VocabWord("纯棉", "名", "cotton", "chún mián"),
                VocabWord("失误", "动", "to make a mistake", "shī wù"),
                VocabWord("歉意", "名", "apology", "qiàn yì"),
                VocabWord("类似", "形", "similar", "lèi sì")
            )
        )
    ),
    grammar = listOf(
        GrammarPoint(
            title = "Making a claim",
            body = "货物严重损坏/数量不符/质量不符，我们向贵公司索赔…美元。根据合同，我们有权利索赔。",
            examples = listOf(
                GrammarExample("这50台冰箱已经无法销售，我们向贵公司索赔50000美元。", "These 50 fridges are unsellable, we claim $50,000 from you.")
            ),
            practice = listOf(
                GrammarPractice("mc", "这50台冰箱已经无法销售，我们向贵公司___50000美元。", listOf("索赔", "赔偿", "调查"), 0)
            )
        ),
        GrammarPoint(
            title = "Responding to a claim",
            body = "怎么会这样呢？我们装运前都经过严格检查。是不是在运输过程中损坏的？您应该向保险公司索赔。我们会认真调查。如果情况属实，我们将赔偿一切损失。希望不要影响以后的合作。",
            examples = listOf(
                GrammarExample("我们的出口商品在装运前都经过严格的检查。", "Our export goods are strictly inspected before shipment."),
                GrammarExample("如果情况属实，我们将按照合同赔偿贵公司的一切损失。", "If confirmed, we'll compensate all your losses per contract.")
            ),
            practice = listOf(
                GrammarPractice("mc", "我们的出口商品在装运前都经过严格的___。", listOf("检查", "包装", "运输"), 0)
            )
        ),
        GrammarPoint(
            title = "Settling a claim",
            body = "经过调查是我们的失误，深表歉意。我们接受索赔要求，赔偿…美元。发错的货物以优惠价格卖给你们。保证以后不会再发生。",
            examples = listOf(
                GrammarExample("我们接受贵公司的索赔要求，赔偿5000美元。", "We accept your claim and will compensate $5,000."),
                GrammarExample("我保证以后不会再发生这种不愉快的事情。", "I guarantee this kind of unpleasantness won't happen again.")
            ),
            practice = listOf(
                GrammarPractice("mc", "我们接受贵公司的索赔要求，___5000美元。", listOf("赔偿", "索赔", "调查"), 0)
            )
        )
    ),
    fillParagraph = FillParagraph(
        text = "五星电器集团发来的冰箱中有50台因为包装问题而严重___，无法销售，包装___的主要原因是包装质量太差，没有加固，这不___合同规定，我们向他们公司___50000美元。王经理让我把___报告传真给他，他们马上___这件事，如果情况___，他们将按照合同___我们公司的损失。",
        blanks = listOf("损坏", "破损", "符合", "索赔", "检测", "调查", "属实", "赔偿")
    ),
    mc = listOf(
        MCQuestion("史密斯先生索赔多少？", listOf("5000美元", "50000美元", "10000美元", "60000美元"), 1),
        MCQuestion("损坏的原因是什么？", listOf("运输过程中的碰撞", "包装质量太差", "装卸不当", "质量问题"), 1),
        MCQuestion("王经理一开始认为应向谁索赔？", listOf("货运公司", "保险公司", "包装公司", "生产商"), 1),
        MCQuestion("第二段对话中，出口商如何解决发错的纯棉衬衣？", listOf("退货", "以优惠价卖给进口商", "销毁", "重新发货"), 1),
        MCQuestion("进口商最终接受纯棉衬衣的条件是什么？", listOf("打8折", "打7折", "免费", "不打折"), 1)
    ),
    builder = listOf(
        BuilderQuestion("这50台冰箱已经无法销售，我们向贵公司___50000美元。", listOf("索赔", "赔偿", "调查"), 0),
        BuilderQuestion("合同规定这批货物的包装必须加固，我们有___根据合同向贵公司索赔。", listOf("权利", "义务", "诚意"), 0),
        BuilderQuestion("如果情况属实，我们将按照合同___贵公司的一切损失。", listOf("赔偿", "索赔", "调查"), 0),
        BuilderQuestion("我保证以后不会再发生这种不___的事情。", listOf("愉快", "遗憾", "合理"), 0)
    )
)

val RevisionTestsMap = mapOf(
    "rev1" to RevisionTest("rev1", "l3", "复习测试 1", "Review · Lessons 1–3", listOf("l1", "l2", "l3"), 10),
    "rev2" to RevisionTest("rev2", "l6", "复习测试 2", "Review · Lessons 4–6", listOf("l4", "l5", "l6"), 10),
    "rev3" to RevisionTest("rev3", "l9", "复习测试 3", "Review · Lessons 7–9", listOf("l7", "l8", "l9"), 10),
    "revFinal" to RevisionTest("revFinal", "l10", "期末总复习", "Final Review · All 10 Lessons", listOf("l1", "l2", "l3", "l4", "l5", "l6", "l7", "l8", "l9", "l10"), 20)
)

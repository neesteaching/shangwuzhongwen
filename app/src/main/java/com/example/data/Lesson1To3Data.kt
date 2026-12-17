package com.example.data

import com.example.data.model.*

val Lesson1 = Lesson(
    id = "l1",
    colorHex = "#3E6B57",
    num = "第一课 · Lesson 1",
    zh = "参观工厂",
    en = "Visiting the Factory",
    intro = "A client tours a factory and its sample room, then reads a company profile — learning to ask about history, workshops, market share, and export markets.",
    dialogues = listOf(
        DialogueScene(
            scene = "在车间 In the workshop",
            lines = listOf(
                DialogueLine("厂长", "欢迎大家到我们厂参观，我先领大家到处看一下，各位有什么问题尽管问。", "Welcome everyone to our factory. I'll lead you around first — feel free to ask any questions."),
                DialogueLine("客户", "李厂长，您能给我们介绍一下贵厂的基本情况吗？", "Director Li, could you tell us about your factory's basic situation?", "Lǐ chǎng zhǎng, nín néng gěi wǒ men jiè shào yí xià guì chǎng de jī běn qíng kuàng ma?"),
                DialogueLine("厂长", "好。我们厂是1991年成立的，主要生产电子产品，现有职工1000多人，占地面积15万平方米。", "Sure. Our factory was founded in 1991, mainly produces electronic goods, has over 1000 staff, and covers 150,000 square meters.", "Hǎo. Wǒ men chǎng shì yī jiǔ jiǔ yī nián chéng lì de, zhǔ yào shēng chǎn diàn zǐ chǎn pǐn, xiàn yǒu zhí gōng yī qiān duō rén, zhàn dì miàn jī shí wǔ wàn píng fāng mǐ."),
                DialogueLine("客户", "我们对贵厂的产品很感兴趣，想到车间看一看，了解一下你们的生产情况。", "We're very interested in your products, and would like to see the workshop to understand your production.", "Wǒ men duì guì chǎng de chǎn pǐn hěn gǎn xìng qù, xiǎng dào chē jiān kàn yi kàn, liǎo jiě yí xià nǐ men de shēng chǎn qíng kuàng."),
                DialogueLine("厂长", "好的，生产车间在这边，旁边是我们的仓库，大家如果有兴趣我们一会儿去看一下。", "Sure, the workshop is this way, and the warehouse is next to it — we can go take a look in a moment.", "Hǎo de, shēng chǎn chē jiān zài zhè biān, páng biān shì wǒ men de cāng kù, dà jiā rú guǒ yǒu xìng qù wǒ men yī huì r qù kàn yí xià."),
                DialogueLine("厂长", "我们厂一共有4个车间，这是最大的一个，也是机器设备最先进的。", "Our factory has 4 workshops in total — this is the biggest one, and also has the most advanced equipment.", "Wǒ men chǎng yí gòng yǒu sì gè chē jiān, zhè shì zuì dà de yí gè, yě shì jī qì shè bèi zuì xiān jìn de."),
                DialogueLine("客户", "这条生产线是进口的还是国产的？", "Is this production line imported or domestically made?", "Zhè tiáo shēng chǎn xiàn shì jìn kǒu de hái shì guó chǎn de?"),
                DialogueLine("厂长", "是前年从德国引进的。", "It was brought in from Germany the year before last.", "Shì qián nián cóng Dé guó yǐn jìn de."),
                DialogueLine("客户", "是全自动的吗？", "Is it fully automatic?", "Shì quán zì dòng de ma?"),
                DialogueLine("厂长", "是的，全部用电脑控制。引进这条生产线以后，我们的产量大大提高了。", "Yes, it's all computer-controlled. Since bringing in this line, our output has increased greatly.", "Shì de, quán bù yòng diàn nǎo kòng zhì. Yǐn jìn zhè tiáo shēng chǎn xiàn yǐ hòu, wǒ men de chǎn liàng dà dà tí gāo le."),
                DialogueLine("客户", "贵厂的设备很先进，工作环境也非常好，给我们留下了深刻的印象。", "Your factory's equipment is very advanced and the working environment is excellent — we're deeply impressed.", "Guì chǎng de shè bèi hěn xiān jìn, gōng zuò huán jìng yě fēi cháng hǎo, gěi wǒ men liú xià le shēn kè de yìn xiàng."),
                DialogueLine("厂长", "这次参观的目的就是让大家了解本厂的情况，希望我们有机会合作。", "The purpose of this visit is for everyone to understand our factory — I hope we'll have a chance to cooperate.", "Zhè cì cān guān de mù dì jiù shì ràng dà jiā liǎo jiě běn chǎng de qíng kuàng, xī wàng wǒ men yǒu jī huì hé zuò."),
                DialogueLine("客户", "我们也希望将来有机会和贵厂合作。", "We also hope to cooperate with your factory in the future.", "Wǒ men yě xī wàng jiāng lái yǒu jī huì hé guì chǎng hé zuò.")
            ),
            questions = listOf(
                "这家工厂是什么时候成立的？面积是多少？",
                "这家工厂有多少职工？",
                "这家工厂的主要产品是什么？",
                "他们先去参观了什么地方？",
                "他们的生产线是什么时候、从哪个国家引进的？",
                "引进新的生产线以后产量提高了吗？",
                "参观完工厂后，客户觉得这家工厂怎么样？"
            )
        ),
        DialogueScene(
            scene = "参观样品室 In the sample room",
            lines = listOf(
                DialogueLine("厂长", "为了让大家更好地了解我们的产品，我再带大家去样品室看看。", "So everyone can better understand our products, let me take you to the sample room.", "Wèi le ràng dà jiā gèng hǎo de liǎo jiě wǒ men de chǎn pǐn, wǒ zài dài dà jiā qù yàng pǐn shì kàn kan."),
                DialogueLine("客户", "你们的产品种类真不少，这都是今年的新产品吗？", "You really have a lot of product types — are these all this year's new products?", "Nǐ men de chǎn pǐn zhǒng lèi zhēn bù shǎo, zhè dōu shì jīn nián de xīn chǎn pǐn ma?"),
                DialogueLine("厂长", "是啊，这批产品是3月份上市的，旁边那些6月份刚上市。", "Yes, this batch launched in March, and those beside them just launched in June.", "Shì a, zhè pī chǎn pǐn shì sān yuè fèn shàng shì de, páng biān nà xiē liù yuè fèn gāng shàng shì."),
                DialogueLine("客户", "贵厂的产品设计很新颖。", "Your factory's product designs are very original.", "Guì chǎng de chǎn pǐn shè jì hěn xīn yǐng."),
                DialogueLine("厂长", "这都是我们研发部自己设计的，与众不同，很受客户欢迎，去年我们的国内市场占有率为20%，排在全国第二位。", "These were all designed in-house by our R&D department — quite unique, very popular with clients. Last year our domestic market share was 20%, ranking second nationally.", "Zhè dōu shì wǒ men yán fā bù zì jǐ shè jì de, yǔ zhòng bù tóng, hěn shòu kè hù huān yíng, qù nián wǒ men de guó nèi shì chǎng zhàn yǒu lǜ wèi èr shí bǎi fēn bǐ, pái zài quán guó dì èr wèi."),
                DialogueLine("客户", "真了不起！贵厂的产品出口吗？", "Impressive! Does your factory export its products?", "Zhēn liǎo bu qǐ! Guì chǎng de chǎn pǐn chū kǒu ma?"),
                DialogueLine("厂长", "有一部分产品出口，主要销往日本、韩国和东南亚，最近我们正在开发北美市场。", "Some products are exported, mainly to Japan, Korea, and Southeast Asia. Recently we've been developing the North American market.", "Yǒu yí bù fen chǎn pǐn chū kǒu, zhǔ yào xiāo wǎng Rì běn, Hán guó hé Dōng nán yà, zuì jìn wǒ men zhèng zài kāi fā Běi Měi shì chǎng."),
                DialogueLine("客户", "你们的年销售额是多少？", "What's your annual sales revenue?", "Nǐ men de nián xiāo shòu é shì duō shǎo?"),
                DialogueLine("厂长", "去年的销售额是6200万元，引进新生产线后，今年的销售额将达到8000万元左右。", "Last year's revenue was 62 million yuan; after bringing in the new production line, this year should reach around 80 million.", "Qù nián de xiāo shòu é shì liù qiān èr bǎi wàn yuán, yǐn jìn xīn shēng chǎn xiàn hòu, jīn nián de xiāo shòu é jiāng dá dào bā qiān wàn yuán zuǒ yòu."),
                DialogueLine("客户", "很不错。这次参观我们收获很大。", "Very good. We've gained a lot from this visit.", "Hěn bú cuò. Zhè cì cān guān wǒ men shōu huò hěn dà."),
                DialogueLine("厂长", "那太好了！欢迎贵公司到我们厂订货。", "Wonderful! We welcome your company to place orders with our factory.", "Nà tài hǎo le! Huān yíng guì gōng sī dào wǒ men chǎng dìng huò.")
            ),
            questions = listOf(
                "他们现在正在参观什么地方？",
                "这些产品是什么时候上市的？",
                "客户觉得这些产品怎么样？",
                "这些产品是哪儿设计的？",
                "他们工厂的产品市场占有率是多少？",
                "他们的产品出口到哪些国家和地区？",
                "他们的年销售额是多少？"
            )
        ),
        DialogueScene(
            scene = "阅读：公司简介 Reading: company profile",
            lines = listOf(
                DialogueLine("简介", "北京时代汽车有限公司成立于1982年，是一家中外合资企业，主要生产各类轿车和汽车配件，产品销往欧洲、美洲、澳洲、东南亚等100多个国家和地区。", "Beijing Times Auto Co., Ltd. was founded in 1982, a Chinese-foreign joint venture mainly producing cars and auto parts, sold to over 100 countries and regions across Europe, the Americas, Australia, and Southeast Asia."),
                DialogueLine("简介", "公司有员工1.5万人，占地面积300多万平方米。本公司有一流的技术和设备，有先进的全自动化生产线，年生产能力为50万辆，2005年销售30万辆，销售额达500亿元人民币。", "The company has 15,000 employees and covers over 3 million square meters. It has first-class technology and equipment, an advanced fully-automated production line, annual capacity of 500,000 vehicles; in 2005 it sold 300,000 vehicles, with revenue reaching 50 billion yuan."),
                DialogueLine("简介", "本公司在香港设立了分公司，在美国、日本、欧洲等地设立了办事处。关于公司的详细情况请浏览我们的网站 www.timesauto.com", "The company has a branch office in Hong Kong, and representative offices in the US, Japan, and Europe. For details, please browse our website www.timesauto.com")
            ),
            questions = listOf(
                "这家公司是一家外国企业吗？",
                "这家公司主要生产什么？",
                "他们的产品主要销往哪儿？",
                "2005年他们的销售量是多少？销售额是多少？",
                "这家公司的分公司在什么地方？他们在美国有分公司吗？"
            )
        )
    ),
    vocabGroups = listOf(
        VocabGroup(
            label = "Dialogue 1 · 在车间",
            words = listOf(
                VocabWord("领", "动", "to lead, guide", "lǐng"),
                VocabWord("尽管", "副", "feel free to; despite", "jǐn guǎn"),
                VocabWord("基本", "形", "basic", "jī běn"),
                VocabWord("占地面积", "名", "area occupied", "zhàn dì miàn jī"),
                VocabWord("职工", "名", "staff and workers", "zhí gōng"),
                VocabWord("电子", "名", "electronic", "diàn zǐ"),
                VocabWord("车间", "名", "workshop", "chē jiān"),
                VocabWord("仓库", "名", "warehouse", "cāng kù"),
                VocabWord("设备", "名", "equipment", "shè bèi"),
                VocabWord("先进", "形", "advanced", "xiān jìn"),
                VocabWord("生产线", "名", "production line", "shēng chǎn xiàn"),
                VocabWord("引进", "动", "to bring in, introduce", "yǐn jìn"),
                VocabWord("全自动", "形", "fully automatic", "quán zì dòng"),
                VocabWord("控制", "动", "to control", "kòng zhì"),
                VocabWord("产量", "名", "output, production", "chǎn liàng"),
                VocabWord("深刻", "形", "deep, profound", "shēn kè")
            )
        ),
        VocabGroup(
            label = "Dialogue 2 · 参观样品室",
            words = listOf(
                VocabWord("样品", "名", "sample", "yàng pǐn"),
                VocabWord("种类", "名", "kind, type", "zhǒng lèi"),
                VocabWord("上市", "动", "to hit the market", "shàng shì"),
                VocabWord("设计", "动", "to design", "shè jì"),
                VocabWord("新颖", "形", "novel, original", "xīn yǐng"),
                VocabWord("研发部", "名", "R&D department", "yán fā bù"),
                VocabWord("与众不同", "成", "out of the ordinary", "yǔ zhòng bù tóng"),
                VocabWord("占有率", "名", "market share", "zhàn yǒu lǜ"),
                VocabWord("开发", "动", "to develop", "kāi fā"),
                VocabWord("销售额", "名", "sales revenue", "xiāo shòu é"),
                VocabWord("收获", "名", "gains", "shōu huò"),
                VocabWord("订货", "动", "to place an order", "dìng huò")
            )
        ),
        VocabGroup(
            label = "Dialogue 3 · 公司简介",
            words = listOf(
                VocabWord("有限公司", "名", "limited company", "yǒu xiàn gōng sī"),
                VocabWord("合资", "动", "joint venture", "hé zī"),
                VocabWord("企业", "名", "enterprise", "qǐ yè"),
                VocabWord("轿车", "名", "car", "jiào chē"),
                VocabWord("配件", "名", "parts, fittings", "pèi jiàn"),
                VocabWord("一流", "形", "first-class", "yī liú"),
                VocabWord("技术", "名", "technology", "jì shù"),
                VocabWord("设立", "动", "to set up, establish", "shè lì"),
                VocabWord("分公司", "名", "branch company", "fēn gōng sī"),
                VocabWord("办事处", "名", "representative office", "bàn shì chù"),
                VocabWord("详细", "形", "detailed", "xiáng xì"),
                VocabWord("浏览", "动", "to browse", "liú lǎn")
            )
        )
    ),
    grammar = listOf(
        GrammarPoint(
            title = "\"贵\" — the honorific \"your\"",
            body = "贵 (guì) politely replaces 你的/你们的 before company-type nouns: 贵厂 (your factory), 贵公司 (your company), 贵行 (your bank), 贵校 (your school). Never used for oneself.",
            examples = listOf(
                GrammarExample("您能给我们介绍一下贵厂的基本情况吗？", "Could you introduce your factory's basic situation?"),
                GrammarExample("我们对贵公司的产品很感兴趣。", "We're very interested in your company's products.")
            ),
            practice = listOf(
                GrammarPractice("mc", "How would you politely ask about \"your bank's\" business?", listOf("你的银行", "贵行", "我们银行"), 1),
                GrammarPractice("mc", "Fill in: 欢迎___公司到我们厂参观。(inviting \"your company\")", listOf("贵", "你", "我们"), 0)
            )
        ),
        GrammarPoint(
            title = "Describing a company: founding, size, output",
            body = "Pattern: [公司/厂] 是/成立于 + year + (成立的), 主要生产/从事 + product/business, 现有员工/职工 + number 人, 占地面积 + area。",
            examples = listOf(
                GrammarExample("我们厂是1991年成立的，主要生产电子产品。", "Our factory was founded in 1991, mainly producing electronics."),
                GrammarExample("北京时代汽车有限公司成立于1982年，是一家中外合资企业。", "Beijing Times Auto Co. was founded in 1982, a Sino-foreign joint venture.")
            ),
            practice = listOf(
                GrammarPractice("mc", "本公司___2005年，主要从事进出口贸易。", listOf("成立于", "占地", "引进"), 0),
                GrammarPractice("mc", "Which word pairs naturally with 占地?", listOf("面积", "职工", "销售额"), 0)
            )
        ),
        GrammarPoint(
            title = "Market share & ranking",
            body = "占有率为 + % ，排在 + 第几位 describes market share and rank. 与众不同 (yǔ zhòng bù tóng) means \"out of the ordinary\".",
            examples = listOf(
                GrammarExample("去年我们的国内市场占有率为20%，排在全国第二位。", "Last year our domestic market share was 20%, ranking second nationally.")
            ),
            practice = listOf(
                GrammarPractice("mc", "我们的产品占有率为30%，___全国第一位。", listOf("排在", "超过", "仅次于"), 0)
            )
        ),
        GrammarPoint(
            title = "Talking about exports & sales revenue",
            body = "主要销往 + place(s) states where a product is sold; 年销售额是/达到 + amount states annual revenue.",
            examples = listOf(
                GrammarExample("主要销往日本、韩国和东南亚。", "Mainly sold to Japan, Korea, and Southeast Asia."),
                GrammarExample("去年的销售额是6200万元。", "Last year's sales revenue was 62 million yuan.")
            ),
            practice = listOf(
                GrammarPractice("mc", "我们的产品主要___日本和韩国。", listOf("销往", "开发", "占有"), 0)
            )
        )
    ),
    fillParagraph = FillParagraph(
        text = "今天我们参观了一家生产___产品的工厂，厂长___着我们到处看了一下。我们对他们的产品很感兴趣，所以先到___了解生产情况。他们厂的设备很___，前年从德国___了一条全自动___，全部用电脑___，___提高了___。这次参观给我们留下了___的印象，我们希望将来有机会和他们合作。",
        blanks = listOf("电子", "领", "车间", "先进", "引进", "生产线", "控制", "产量", "大大", "深刻")
    ),
    mc = listOf(
        MCQuestion("这家工厂是什么时候成立的？", listOf("1991年", "1982年", "2001年", "1999年"), 0),
        MCQuestion("工厂的生产线是从哪个国家引进的？", listOf("日本", "美国", "德国", "韩国"), 2),
        MCQuestion("去年工厂的国内市场占有率是多少？", listOf("10%", "20%", "30%", "50%"), 1),
        MCQuestion("工厂的产品主要出口到哪些地区？", listOf("欧洲和非洲", "日本、韩国和东南亚", "中东", "南美"), 1)
    ),
    builder = listOf(
        BuilderQuestion("您能给我们介绍一下___的基本情况吗？（respectful \"your factory\"）", listOf("你厂", "贵厂", "我们厂"), 1),
        BuilderQuestion("我们厂一共有4个车间，这是最大的一个，也是机器设备最___的。", listOf("先进", "引进", "控制"), 0),
        BuilderQuestion("去年我们的国内市场占有率为20%，___全国第二位。", listOf("排在", "占有", "引进"), 0)
    )
)

val Lesson2 = Lesson(
    id = "l2",
    colorHex = "#9C7A2E",
    num = "第二课 · Lesson 2",
    zh = "我们开始开会",
    en = "Let's Start the Meeting",
    intro = "A department meeting tackles two agenda items: complaints about after-sales service, and how to boost sales without a price war — plus a quarterly sales report full of comparison language.",
    dialogues = listOf(
        DialogueScene(
            scene = "议题一：售后服务问题 Agenda 1: after-sales service",
            lines = listOf(
                DialogueLine("主持人", "大家好，我们开始开会。今天的会议有两个议题：一是讨论近期出现的售后服务的问题；二是安排下半年的工作计划。下面先请李经理谈一谈售后服务的问题。", "Hello everyone, let's begin. Today's meeting has two agenda items: first, recent after-sales service issues; second, planning next half-year's work. First, let's have Manager Li discuss the service issue."),
                DialogueLine("李经理", "最近我们接到一些投诉电话，顾客对我们的售后服务很不满意。公司希望我们部门能尽快解决这个问题。", "We've recently received complaint calls — customers are very unhappy with our after-sales service. The company hopes our department can resolve this ASAP."),
                DialogueLine("主持人", "下面请大家自由发言，说说自己的看法。", "Now let's open the floor — please share your views."),
                DialogueLine("小李", "我们对公司的新产品不太了解，不能及时解决顾客遇到的问题，所以顾客意见比较大。", "We don't know the new products well enough to promptly solve customer problems, so complaints are common."),
                DialogueLine("小王", "我认为可以请研发部的同事每周给我们做一次报告，介绍公司的新产品。", "I think we could ask R&D colleagues to brief us weekly on new products."),
                DialogueLine("李经理", "这个办法很好，会后我和研发部经理商量一下。", "Good idea — after the meeting I'll discuss it with the R&D manager."),
                DialogueLine("小刘", "我们只有两部服务热线电话，常常占线，顾客的电话打不进来。", "We only have two service hotlines, often busy, so customers can't get through."),
                DialogueLine("小张", "我觉得最重要的一点是我们缺乏服务意识，以为产品卖出去了任务就完成了。", "I think the key point is we lack a service mindset — thinking the job's done once the product is sold."),
                DialogueLine("李经理", "我非常同意小张的看法。很多员工没有认识到售后服务的重要性，不知道售后服务也是销售的一部分，以为是在帮顾客的忙。", "I fully agree with Xiao Zhang. Many staff don't realize after-sales service is part of the sale itself, thinking it's just doing customers a favor."),
                DialogueLine("主持人", "大家的发言都很好。由于时间关系，今天售后服务的问题就讨论到这儿，下面我们讨论下一个问题。", "Great points, everyone. Due to time, let's stop the service discussion here and move to the next topic.")
            ),
            questions = listOf(
                "他们今天开会讨论什么问题？",
                "他们部门出现了什么问题？",
                "小李认为问题的原因是什么？大家认为该怎么解决？",
                "小刘认为问题的原因是什么？",
                "小张认为问题的原因是什么？",
                "李经理认为问题的原因是什么？"
            )
        ),
        DialogueScene(
            scene = "议题二：如何增加销量 Agenda 2: how to increase sales",
            lines = listOf(
                DialogueLine("王经理", "明年的工作计划我们就讨论到这儿，下面讨论第二个议题：如何增加我们的销量。请大家谈谈自己的看法。", "Let's stop next year's plan there — now, agenda item two: how to increase our sales. Please share your views."),
                DialogueLine("小赵", "现在市场竞争很激烈，我认为可以考虑降价销售，用低价格来吸引消费者。", "Competition is fierce right now — I think we should consider lowering prices to attract consumers."),
                DialogueLine("小陈", "我不主张和对手打价格战。我们的价格已经很低了，如果再降，即使销量增长了，利润也不会增长。", "I don't advocate a price war with rivals. Our prices are already low — if we lower further, even if sales grow, profit won't."),
                DialogueLine("小孙", "我也反对打价格战，我们降价对手也会跟着降价，最后的结果是两败俱伤，对谁都没有好处。", "I also oppose a price war — if we cut prices, rivals will too, and it ends badly for both sides."),
                DialogueLine("小赵", "你们说得都很有道理，可是现在我们的竞争对手已经降价了，我们没有选择。", "You both make sense, but our competitors have already cut prices — we have no choice."),
                DialogueLine("小陈", "现在消费者选择产品并不是完全根据价格，而是根据性价比，包括质量、设计和服务等，我们应该在这些方面多想想办法。", "Consumers don't choose products purely by price now, but by value-for-money — quality, design, service. We should focus there instead."),
                DialogueLine("小孙", "小陈说得很对，市场上最受欢迎的不是最便宜的产品而是性价比高的产品。", "Xiao Chen is right — the most popular products aren't the cheapest, but the best value."),
                DialogueLine("小赵", "我保留我的意见，如果不直接降价也可以考虑搞一些促销活动。", "I'll reserve my opinion — if not a direct price cut, we could still run some promotions."),
                DialogueLine("王经理", "看来大家的看法不太一样，下次会议再讨论。没有其他问题的话，今天的会就到这儿，散会。", "It seems opinions differ — let's discuss again next time. If there's nothing else, that's all for today. Meeting adjourned.")
            ),
            questions = listOf(
                "他们刚才讨论了什么问题？现在正在讨论什么问题？",
                "小赵认为怎么做才能增加销量？",
                "小陈同意小赵的看法吗？他的理由是什么？",
                "小孙有什么看法？",
                "消费者选择产品的时候最关心的是什么？",
                "小陈认为应该怎么做？小赵同意他的做法吗？"
            )
        ),
        DialogueScene(
            scene = "季度销售报告 Quarterly sales report (reading)",
            lines = listOf(
                DialogueLine("销售经理", "第一季度是电脑销售的淡季，不过今年我们的销售情况不错。1—3月份，台式电脑总销量为20万台，和上一季度基本持平，同比增长22%。", "Q1 is the off-season for computers, but our sales are good this year. Jan–Mar, desktop sales totaled 200,000 units, level with last quarter, up 22% year-on-year."),
                DialogueLine("销售经理", "由于笔记本电脑价格逐渐下降，销量直线上升，达到了12万台，和上一季度相比增长30%，和去年同期相比增长150%。", "As laptop prices have gradually fallen, sales have risen sharply to 120,000 units — up 30% from last quarter, and up 150% year-on-year."),
                DialogueLine("销售经理", "第一季度的总销售额为36亿元人民币，同比增长40%。目前，我们的国内市场占有率为22.7%，超过了老对手长城电脑，仅次于戴尔电脑，排在第二位。", "Q1 total revenue was 3.6 billion yuan, up 40% year-on-year. Our domestic market share is now 22.7%, overtaking old rival Great Wall Computers, second only to Dell."),
                DialogueLine("销售经理", "戴尔电脑和长城电脑的市场占有率分别为29%和18%。", "Dell and Great Wall's market shares are 29% and 18% respectively.")
            ),
            questions = listOf(
                "谁正在会议上发言？他的发言内容是什么？",
                "第一季度台式电脑的销量是多少？和以前的销售情况相比怎么样？",
                "笔记本电脑销量增加的原因是什么？",
                "第一季度笔记本电脑的销量是多少？和以前相比怎么样？",
                "他们公司第一季度的总销售额是多少？和去年第一季度相比增长了多少？",
                "介绍一下戴尔电脑、长城电脑和他们公司在中国市场上的占有率和排名。"
            )
        )
    ),
    vocabGroups = listOf(
        VocabGroup(
            label = "Dialogue 1 · 售后服务问题",
            words = listOf(
                VocabWord("售后服务", "名", "after-sales service", "shòu hòu fú wù"),
                VocabWord("主持人", "名", "host, chair", "zhǔ chí rén"),
                VocabWord("议题", "名", "agenda item", "yì tí"),
                VocabWord("投诉", "动", "to complain", "tóu sù"),
                VocabWord("尽快", "副", "as soon as possible", "jǐn kuài"),
                VocabWord("发言", "动", "to speak (at a meeting)", "fā yán"),
                VocabWord("热线", "名", "hotline", "rè xiàn"),
                VocabWord("缺乏", "动", "to lack", "quē fá"),
                VocabWord("意识", "名", "awareness", "yì shí"),
                VocabWord("重要性", "名", "importance", "zhòng yào xìng")
            )
        ),
        VocabGroup(
            label = "Dialogue 2 · 增加销量",
            words = listOf(
                VocabWord("增加", "动", "to increase", "zēng jiā"),
                VocabWord("竞争", "动", "to compete", "jìng zhēng"),
                VocabWord("激烈", "形", "fierce, intense", "jī liè"),
                VocabWord("降价", "动", "to lower price", "jiàng jià"),
                VocabWord("吸引", "动", "to attract", "xī yǐn"),
                VocabWord("消费者", "名", "consumer", "xiāo fèi zhě"),
                VocabWord("价格战", "名", "price war", "jià gé zhàn"),
                VocabWord("利润", "名", "profit", "lì rùn"),
                VocabWord("性价比", "名", "value for money", "xìng jià bǐ"),
                VocabWord("保留", "动", "to reserve (an opinion)", "bǎo liú"),
                VocabWord("促销", "动", "to promote (sales)", "cù xiāo"),
                VocabWord("散会", "动", "meeting adjourned", "sàn huì")
            )
        ),
        VocabGroup(
            label = "Dialogue 3 · 销售报告",
            words = listOf(
                VocabWord("季度", "名", "quarter", "jì dù"),
                VocabWord("淡季", "名", "off-season", "dàn jì"),
                VocabWord("持平", "动", "to remain level", "chí píng"),
                VocabWord("同比", "副", "year-on-year", "tóng bǐ"),
                VocabWord("超过", "动", "to exceed", "chāo guò"),
                VocabWord("仅次于", "动", "second only to", "jǐn cì yú"),
                VocabWord("分别", "副", "respectively", "fēn bié")
            )
        )
    ),
    grammar = listOf(
        GrammarPoint(
            title = "Running a meeting: opening, giving the floor, closing",
            body = "Opening: 我们开始开会。今天的会议有…个议题：一是…，二是… . Giving the floor: 下面请…发言 / 下面请大家自由发言. Closing an item: …就讨论到这儿 / 没有其他问题的话，散会。",
            examples = listOf(
                GrammarExample("今天的会议有两个议题：一是讨论售后服务的问题，二是安排下半年的工作计划。", "Today's meeting has two agenda items: first, after-sales service; second, next half-year's plan.")
            ),
            practice = listOf(
                GrammarPractice("mc", "今天的会议有两个___：一是产品问题，二是销售计划。", listOf("议题", "热线", "折扣"), 0),
                GrammarPractice("mc", "\"Let's open the floor\" is best expressed as:", listOf("下面请大家自由发言", "这已经是最低价了", "考虑到以后的合作"), 0)
            )
        ),
        GrammarPoint(
            title = "Agreeing & disagreeing in discussion",
            body = "Agree: 我(非常/完全)同意…的看法 / …说得很有道理. Disagree: 我不主张… / 我反对… / 我保留我的意见.",
            examples = listOf(
                GrammarExample("我非常同意小张的看法。", "I fully agree with Xiao Zhang's view."),
                GrammarExample("我不主张和对手打价格战。", "I don't advocate a price war with rivals.")
            ),
            practice = listOf(
                GrammarPractice("mc", "我完全___你的意见。（I completely agree with your view.）", listOf("同意", "反对", "保留"), 0),
                GrammarPractice("mc", "我___打价格战。(I don't advocate...)", listOf("不主张", "完全同意", "说得很对"), 0)
            )
        ),
        GrammarPoint(
            title = "\"分别\" — respectively",
            body = "分别 (fēnbié) introduces two or more parallel figures matched to items just listed — like English \"respectively\".",
            examples = listOf(
                GrammarExample("戴尔电脑和长城电脑的市场占有率分别为29%和18%。", "Dell and Great Wall's market shares are 29% and 18% respectively.")
            ),
            practice = listOf(
                GrammarPractice("mc", "A公司和B公司的市场占有率___为25%和15%。", listOf("分别", "仅次于", "超过"), 0)
            )
        ),
        GrammarPoint(
            title = "\"同比\" vs. \"环比\" — two ways to compare change",
            body = "同比 (tóngbǐ) compares to the same period last year. 环比 (huánbǐ) compares to the immediately preceding period. Both pair with 增长 (increase) or 下降 (decrease).",
            examples = listOf(
                GrammarExample("第一季度的总销售额同比增长40%。", "Q1 total revenue rose 40% year-on-year."),
                GrammarExample("2008年9月，公司一共销售了51228辆汽车，环比增长27.3%。", "In September 2008, the company sold 51,228 cars in total, up 27.3% from the previous month.")
            ),
            practice = listOf(
                GrammarPractice("mc", "跟去年同一时期相比，属于___。", listOf("同比", "环比", "持平"), 0),
                GrammarPractice("mc", "跟上个月相比，属于___。", listOf("同比", "环比", "分别"), 1)
            )
        ),
        GrammarPoint(
            title = "Describing trends: 持平 / 增长 / 超过 / 仅次于",
            body = "持平 = level/unchanged; 增长/上升 = increase/rise; 下降 = decrease; 直线上升 = sharp rise; 超过 = to exceed; 仅次于 = second only to.",
            examples = listOf(
                GrammarExample("台式电脑总销量和上一季度基本持平。", "Total desktop sales were basically level with last quarter."),
                GrammarExample("我们的市场占有率超过了长城电脑，仅次于戴尔电脑。", "Our market share overtook Great Wall, second only to Dell.")
            ),
            practice = listOf(
                GrammarPractice("mc", "销量比上个月高很多，可以说销量___。", listOf("直线上升", "持平", "下降"), 0)
            )
        )
    ),
    fillParagraph = FillParagraph(
        text = "今天我们部门开会讨论了明年的工作计划和怎么___销量的问题，大家对第二个议题的看法不太一样。小赵认为现在市场竞争很___，只有低价格才能___消费者，他认为应该降价或者搞一些___活动。小陈和小孙不主张打___，他们认为现在的价格已经很低了，再降价会影响公司的___，而且价格战的结果是___，对谁都没有好处。",
        blanks = listOf("增加", "激烈", "吸引", "促销", "价格战", "利润", "两败俱伤")
    ),
    mc = listOf(
        MCQuestion("公司这次开会讨论了几个议题？", listOf("一个", "两个", "三个", "四个"), 1),
        MCQuestion("小李认为售后服务问题的原因是什么？", listOf("价格太高", "对新产品不了解", "热线太多", "员工太少"), 1),
        MCQuestion("小陈认为该怎么增加销量？", listOf("打价格战", "提高性价比", "裁员", "涨价"), 1),
        MCQuestion("第一季度笔记本电脑销量同比增长了多少？", listOf("22%", "30%", "150%", "40%"), 2),
        MCQuestion("公司的国内市场占有率排在第几位？", listOf("第一", "第二", "第三", "第四"), 1)
    ),
    builder = listOf(
        BuilderQuestion("今天的会议有两个___：一是售后服务问题，二是工作计划。", listOf("议题", "热线", "折扣"), 0),
        BuilderQuestion("我非常___小张的看法。（I strongly agree with Xiao Zhang's view.）", listOf("反对", "同意", "保留"), 1),
        BuilderQuestion("戴尔电脑和长城电脑的市场占有率___为29%和18%。", listOf("分别", "仅次于", "超过"), 0),
        BuilderQuestion("第一季度总销售额___增长了40%。（vs. last year）", listOf("环比", "同比", "持平"), 1)
    )
)

val Lesson3 = Lesson(
    id = "l3",
    colorHex = "#2C5F9C",
    num = "第三课 · Lesson 3",
    zh = "我对你们的新产品很感兴趣",
    en = "I'm Very Interested in Your New Product",
    intro = "Learn to pitch a product's technology, design, and materials — over the phone, on the shop floor, and in a promotional business letter.",
    dialogues = listOf(
        DialogueScene(
            scene = "电话推荐产品 Recommending a product by phone",
            lines = listOf(
                DialogueLine("王经理", "史密斯先生，你好！我想向贵公司推荐一款我们新研发的冰箱。", "Hello Mr. Smith! I'd like to recommend a newly developed refrigerator to your company."),
                DialogueLine("史密斯", "好啊，这款冰箱有什么特点？是什么时候上市的？销售情况怎么样？", "Sure, what are its features? When did it launch? How are sales?"),
                DialogueLine("王经理", "这款冰箱上市两个月了，因为节能环保、设计人性化，很受消费者欢迎。", "It launched two months ago — being energy-saving, eco-friendly, and user-oriented in design, it's very popular with consumers."),
                DialogueLine("史密斯", "是环保冰箱啊，我很感兴趣，您能给我详细介绍一下吗？", "Ah, an eco-friendly fridge — I'm very interested. Could you give me a detailed introduction?"),
                DialogueLine("王经理", "这款冰箱采用了先进的节能技术，和同类产品比能省电20%。", "It uses advanced energy-saving technology, using 20% less electricity than comparable products."),
                DialogueLine("史密斯", "哇，真了不起。光这一点就能吸引不少消费者。", "Wow, impressive. That alone would attract quite a few consumers."),
                DialogueLine("王经理", "除了节能，新冰箱还用电脑控制温度，这一技术也是目前最先进的。", "Besides saving energy, the new fridge uses computer-controlled temperature — also the most advanced tech available."),
                DialogueLine("史密斯", "这应该也是受消费者欢迎的一个重要原因。", "That must be another key reason for its popularity."),
                DialogueLine("王经理", "是的，另外，冰箱的设计也很人性化，可以显示时间，还可以及时提醒关冰箱门。", "Yes, and the design is very user-friendly too — it shows the time, and reminds you to close the fridge door."),
                DialogueLine("史密斯", "你们的研发人员想得可真周到。有这么多优点，价格也不便宜吧？", "Your R&D team really thought of everything. With so many advantages, it can't be cheap, right?"),
                DialogueLine("王经理", "和普通冰箱比，这款冰箱价格是高了一些，不过中国有句俗话说\"一分钱一分货\"。", "Compared to ordinary fridges, it is a bit pricier — but as a Chinese saying goes, \"you get what you pay for.\""),
                DialogueLine("史密斯", "有道理。我对你们的新产品很感兴趣，您能给我寄一份产品目录和说明书吗？", "Fair point. I'm very interested — could you send me a product catalog and manual?"),
                DialogueLine("王经理", "没问题，欢迎贵公司前来订货。", "No problem — we welcome your company to place an order.")
            ),
            questions = listOf(
                "王经理为什么给史密斯先生打电话？",
                "王经理公司的新产品是什么时候上市的？卖得怎么样？",
                "在节能省电方面，这款冰箱有什么特点？",
                "在控制温度方面，这款冰箱的特点是什么？",
                "史密斯先生为什么说研发人员想得很周到？",
                "这款冰箱的价格怎么样？"
            )
        ),
        DialogueScene(
            scene = "商场里 At the sporting goods store",
            lines = listOf(
                DialogueLine("顾客", "我想买只网球拍，您能给我推荐一款适合初学者用的吗？", "I'd like to buy a tennis racket — could you recommend one for beginners?"),
                DialogueLine("售货员", "我推荐您买这款王子牌N5球拍吧，它采用了先进的纳米技术，能更好地控制球的方向，很适合初学者使用，卖得非常好。", "I recommend this Prince N5 racket — it uses advanced nanotechnology for better ball control, great for beginners, and sells very well."),
                DialogueLine("顾客", "这款球拍用的是什么材料？", "What material is this racket made of?"),
                DialogueLine("售货员", "它用的是碳素纤维，和传统球拍相比，重量轻，结实耐用。", "It's made of carbon fiber — compared to traditional rackets, it's lighter, sturdy, and durable."),
                DialogueLine("顾客", "是很轻，样子也很漂亮，握在手里的感觉也不错。", "It is light, and it looks nice too — feels good in the hand."),
                DialogueLine("售货员", "另外，这款球拍的设计非常人性化，手柄用的是速干材料，不怕出汗，用起来很舒服。", "Also, the design is very user-friendly — the handle uses quick-drying material, so sweat isn't a problem, comfortable to use."),
                DialogueLine("顾客", "要是不合适能退换吗？", "If it doesn't suit me, can I return or exchange it?"),
                DialogueLine("售货员", "当然可以，七天之内可以退货，一个月之内免费更换。", "Of course — you can return it within 7 days, and exchange it free within a month."),
                DialogueLine("顾客", "那我就放心了。", "That puts my mind at ease."),
                DialogueLine("售货员", "因为是知名品牌，售后服务您不用担心，一年之内如果有质量问题，厂家免费为您修理，一年以后只收取材料费。", "It's a well-known brand, so don't worry about after-sales — within a year, the manufacturer repairs quality issues for free; after a year, you'd only pay for materials."),
                DialogueLine("顾客", "谢谢您给我介绍了这么多，我决定买这款。", "Thanks for explaining so much — I've decided to buy this one.")
            ),
            questions = listOf(
                "顾客来买什么？售货员给他推荐了哪一款商品？",
                "售货员为什么推荐这一款球拍？",
                "这款球拍用的是什么材料？有什么特点？",
                "这款球拍的设计怎么样？",
                "买了这款球拍以后多长时间之内可以退换？",
                "请介绍一下这款球拍的售后服务情况。"
            )
        ),
        DialogueScene(
            scene = "推销信（阅读）Promotional letter (reading)",
            lines = listOf(
                DialogueLine("信件", "本公司生产的折叠自行车可以在20秒钟之内不用任何工具折叠或者展开。折叠后体积小，可以放在汽车的行李箱里或者办公室内。", "Our folding bicycles can fold or unfold in 20 seconds without any tools. Once folded they're compact — small enough for a car trunk or an office."),
                DialogueLine("信件", "因为我们使用了最新的合成材料，重量比一般自行车轻很多，可以提着上楼、坐电梯、乘地铁，非常方便。除此之外，产品的设计时尚现代，深受消费者喜爱。", "Using the latest composite materials, it's much lighter than a regular bike — easy to carry upstairs, into elevators, or onto the subway. It also has a stylish, modern design, much loved by consumers."),
                DialogueLine("信件", "随信附上本公司的产品目录和图片，如果您对我们的产品感兴趣，欢迎来函联系。敬祝商祺！", "Enclosed please find our product catalog and photos. If interested, please write back to us. Best regards!")
            ),
            questions = listOf(
                "这家美国公司的主要产品是什么？",
                "他们的产品在欧美市场的销售情况怎么样？",
                "他们公司为什么写这封信？这封信是写给谁的？",
                "把他们生产的自行车折叠起来要用多长时间？需要什么工具？",
                "他们公司的折叠自行车用的是什么材料？重量怎么样？",
                "他们的产品在设计方面有什么特点？",
                "除了这封信，这家美国公司还寄来了别的材料吗？"
            )
        )
    ),
    vocabGroups = listOf(
        VocabGroup(
            label = "Dialogue 1 · 电话推荐产品",
            words = listOf(
                VocabWord("推荐", "动", "to recommend", "tuī jiàn"),
                VocabWord("款", "量", "style, kind (measure word)", "kuǎn"),
                VocabWord("节能", "动", "to save energy", "jié néng"),
                VocabWord("环保", "形", "environmentally friendly", "huán bǎo"),
                VocabWord("人性化", "形", "user-friendly, humanized", "rén xìng huà"),
                VocabWord("采用", "动", "to adopt, use", "cǎi yòng"),
                VocabWord("显示", "动", "to display", "xiǎn shì"),
                VocabWord("优点", "名", "advantage, merit", "yōu diǎn"),
                VocabWord("目录", "名", "catalog", "mù lù"),
                VocabWord("说明书", "名", "instruction manual", "shuō míng shū")
            )
        ),
        VocabGroup(
            label = "Dialogue 2 · 商场里",
            words = listOf(
                VocabWord("初学者", "名", "beginner", "chū xué zhě"),
                VocabWord("材料", "名", "material", "cái liào"),
                VocabWord("传统", "形", "traditional", "chuán tǒng"),
                VocabWord("结实", "形", "sturdy", "jiē shi"),
                VocabWord("耐用", "形", "durable", "nài yòng"),
                VocabWord("手柄", "名", "handle", "shǒu bǐng"),
                VocabWord("速干", "形", "quick-drying", "sù gān"),
                VocabWord("退货", "动", "to return goods", "tuì huò"),
                VocabWord("更换", "动", "to exchange, replace", "gēng huàn"),
                VocabWord("品牌", "名", "brand", "pǐn pái")
            )
        ),
        VocabGroup(
            label = "Dialogue 3 · 推销信",
            words = listOf(
                VocabWord("畅销", "动", "to sell well", "chàng xiāo"),
                VocabWord("折叠", "动", "to fold", "zhé dié"),
                VocabWord("展开", "动", "to unfold", "zhǎn kāi"),
                VocabWord("体积", "名", "volume, size", "tǐ jī"),
                VocabWord("合成", "形", "synthetic, composite", "hé chéng"),
                VocabWord("附上", "动", "to enclose, attach", "fù shàng"),
                VocabWord("函", "名", "letter", "hán"),
                VocabWord("敬祝", "动", "to respectfully wish", "jìng zhù"),
                VocabWord("商祺", "名", "best regards (business closing)", "shāng qí")
            )
        )
    ),
    grammar = listOf(
        GrammarPoint(
            title = "Recommending a product",
            body = "我想向贵公司推荐一款… (I'd like to recommend … to your company) or 我推荐您买这款… (I recommend you buy this…) — both common openers for a sales pitch.",
            examples = listOf(
                GrammarExample("我想向贵公司推荐一款我们新研发的冰箱。", "I'd like to recommend a newly developed fridge to your company."),
                GrammarExample("我推荐您买这款王子牌N5球拍。", "I recommend you buy this Prince N5 racket.")
            ),
            practice = listOf(
                GrammarPractice("mc", "我想___贵公司推荐一款新产品。", listOf("向", "对", "从"), 0),
                GrammarPractice("mc", "我___您买这款球拍。(I recommend you buy...)", listOf("推荐", "显示", "采用"), 0)
            )
        ),
        GrammarPoint(
            title = "Describing technology & function",
            body = "采用了先进的…技术，和同类产品比… (uses advanced … technology, compared to similar products …); 用电脑控制… (computer-controlled …).",
            examples = listOf(
                GrammarExample("这款冰箱采用了先进的节能技术，和同类产品比能省电20%。", "This fridge uses advanced energy-saving tech, using 20% less power than similar products.")
            ),
            practice = listOf(
                GrammarPractice("mc", "这款产品___了最新的纳米技术。", listOf("采用", "显示", "控制"), 0)
            )
        ),
        GrammarPoint(
            title = "Asking about materials",
            body = "这(款/件)…用的是什么材料? → answer with …用的是… or 是…做的.",
            examples = listOf(
                GrammarExample("这款球拍用的是什么材料？", "What material is this racket made of?"),
                GrammarExample("它用的是碳素纤维。", "It's made of carbon fiber.")
            ),
            practice = listOf(
                GrammarPractice("mc", "这件衣服___的是纯棉。", listOf("用", "决定", "展开"), 0)
            )
        ),
        GrammarPoint(
            title = "After-sales service phrases",
            body = "X天之内可以退货，X个月之内免费更换 (can be returned within X days, exchanged free within X months); 一年之内如果有质量问题，免费维修 (free repair for one year if there's a quality issue).",
            examples = listOf(
                GrammarExample("七天之内可以退货，一个月之内免费更换。", "You can return it within 7 days, exchange it free within a month.")
            ),
            practice = listOf(
                GrammarPractice("mc", "一年之内如果有质量问题，我们___为您修理。", listOf("免费", "有效期", "折扣"), 0)
            )
        ),
        GrammarPoint(
            title = "Business letter conventions",
            body = "Promotional letters commonly use: 随信附上… (enclosed please find…), 欢迎来函联系 (please write back if interested), and close with 敬祝 商祺 (respectful business closing).",
            examples = listOf(
                GrammarExample("随信附上本公司的产品目录和图片。", "Enclosed please find our product catalog and photos.")
            ),
            practice = listOf(
                GrammarPractice("mc", "商务信件常用___附上产品目录。", listOf("随信", "随时", "随后"), 0)
            )
        )
    ),
    fillParagraph = FillParagraph(
        text = "今天北京五星电器集团的王经理来电话___他们公司新研发的冰箱。这___冰箱刚___不久，最大的优点是___，和同类产品比能省电20%。另外，设计也很___，很受消费者欢迎。我对他们的新产品很感兴趣，请他们给我寄一份产品___和___。",
        blanks = listOf("推荐", "款", "上市", "节能", "人性化", "目录", "说明书")
    ),
    mc = listOf(
        MCQuestion("王经理向史密斯推荐的是什么产品？", listOf("空调", "冰箱", "洗衣机", "电视"), 1),
        MCQuestion("这款冰箱最大的技术优点是什么？", listOf("更便宜", "更省电", "更轻", "更快"), 1),
        MCQuestion("网球拍售货员推荐的是什么品牌？", listOf("耐克", "王子牌", "阿迪达斯", "美津浓"), 1),
        MCQuestion("这款球拍用什么材料制成？", listOf("木头", "塑料", "碳素纤维", "铝合金"), 2),
        MCQuestion("折叠自行车折叠需要多长时间？", listOf("5秒", "20秒", "1分钟", "5分钟"), 1)
    ),
    builder = listOf(
        BuilderQuestion("我想向贵公司___一款我们新研发的冰箱。", listOf("推荐", "控制", "退货"), 0),
        BuilderQuestion("这款冰箱___了先进的节能技术。", listOf("采用", "显示", "更换"), 0),
        BuilderQuestion("这款球拍___的是碳素纤维。", listOf("用", "控制", "展开"), 0),
        BuilderQuestion("一年之内如果有质量问题，厂家___为您修理。", listOf("免费", "有效期", "折扣"), 0)
    )
)

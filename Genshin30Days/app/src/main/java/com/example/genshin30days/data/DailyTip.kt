package com.example.genshin30days.data

import androidx.annotation.DrawableRes

data class DailyTip(
    val dayNumber: Int,
    val title: String,
    val description: String,
    @param:DrawableRes val imageRes: Int
)

// Список из 30 дней.
// Я заполнил первые 5 для примера, тебе нужно будет добавить остальные 25 (можешь просто копировать и менять текст/картинки).
val thirtyDaysTips = listOf(
    DailyTip(
        dayNumber = 1,
        title = "Wanderer",
        description = "A wayfaring figure whose identity is a mystery. He dresses like a mountain ascetic, but he certainly does not act the part.",
        imageRes = com.example.genshin30days.R.drawable.my_love
    ),
    DailyTip(
        dayNumber = 2,
        title = "Durin",
        description = "A dragon created by the Hexenzirkel witch Andersdotter in the storybook world of Simulanka, initially likened after the original Durin in an attempt to write a new ending for the original's tale. Through the Art of Khemia, Durin was granted a synthetic human body by Albedo, which he used to integrate himself into Mondstadt society.",
        imageRes = com.example.genshin30days.R.drawable.durin
    ),
    DailyTip(
        dayNumber = 3,
        title = "Nahida",
        description = "As Lesser Lord Kusanali and the Dendro Archon, she strives to have a stronger presence in Sumeru now that she has been freed from her extensive confinement in the Sanctuary of Surasthana.",
        imageRes = com.example.genshin30days.R.drawable.nahida
    ),
    DailyTip(
        dayNumber = 4,
        title = "Emergency Food",
        description = "Paimon is the deuteragonist of Genshin Impact. She is a quest-exclusive NPC who accompanies the Traveler throughout their adventure in Teyvat as their guide. She met the Traveler when the latter fished her out of the sea, after which she mentions she would have drowned if not saved by the Traveler. Despite her omnipresence in the story, marketing, and player communication, Paimon is something of an enigma with regard to the plot and Teyvat. Nothing is known about her life between the Cataclysm and prior to meeting the Traveler, nor what she was doing or what she was like prior to her arrival in Khaenri'ah, and even her basic nature is still unclear. It seems that even Paimon herself does not remember these details; she admits to Dr. Luneva that she isn't sure what her own species is, but is basically a human on a medical level. What is known according to herself is that she never encountered trouble, and the worst thing that ever happened was that she got 'super tired, got caught in some strange whirlpool and sucked out to sea', which was resolved when the Traveler fished her out.\n" +
                "\n" +
                "Kukulkan calls her an emissary, but who she is affiliated to, if anyone, is unclear given her severed ties to both Celestia and Khaenri'ah. However, she remains affected by any changes to Irminsul, which only affects those native to Teyvat.\n" +
                "\n" +
                "She is resistant to certain phenomena which would usually require a Vision or other elemental affinity to withstand, such as concentrated Ley Line energy and Abyssal contamination. When Mavuika stated that Paimon shouldn't accompany her and the Traveler to the final battle in the Night Kingdom, it was because the Abyss would likely make the non-combatant Paimon a target, not that the lethal levels of corruption would do any harm to her. Even without a Vision or any apparent elemental affinity, she is able to dive with the Traveler in Fontaine, and is shown speaking underwater.\n" +
                "\n" +
                "As a being of Celestia, Paimon is uniquely vulnerable to the energy emanating from the anti-Celestia weapon being created by Project Mistilteinn, which radiates from Snezhnograd and covers the Snezhnayan mainland. This energy field generally made her ill, until Mitya infused her with another form of energy that cancelled it out.",
        imageRes = com.example.genshin30days.R.drawable.emergency_food
    ),
    DailyTip(
        dayNumber = 5,
        title = "Yanfei",
        description = "One of the few half-illuminated-beasts who have not signed a contract with Rex Lapis, Yanfei nevertheless works for the betterment of Liyue as a premier legal advisor who values fairness.",
        imageRes = com.example.genshin30days.R.drawable.yanfei
    ),
    DailyTip(
        dayNumber = 6,
        title = "Amber",
        description = "As the only remaining Outrider of the Knights of Favonius, she is always ready to help the citizens of Mondstadt — whether it be something simple or perhaps a more challenging task.",
        imageRes = com.example.genshin30days.R.drawable.amber
    ),
    DailyTip(
        dayNumber = 7,
        title = "Columbina",
        description = "Known as the Moon Goddess of Nod-Krai, Kuutar to the Frostmoon Scions, and formerly The Damselette, Third of the Fatui Harbingers, she was born into an unkind world and cast into solitude from the moment of her creation. Once a wanderer of looping paths and fading memories, she found her identity through the bonds she formed and the quiet hopes she claimed as her own. Though she bears many names, to those closest to her she is Columbina Hyposelenia—and she prefers it that way.",
        imageRes = com.example.genshin30days.R.drawable.columbina
    ),
    DailyTip(
        dayNumber = 8,
        title = "Furina",
        description = "Introduced as the flamboyant and overconfident Hydro Archon, Furina's theatrics are eventually revealed to be a carefully maintained public persona, which she later abandons in favor of living a humbler life as an actress and artistic consultant.",
        imageRes = com.example.genshin30days.R.drawable.furina
    ),
    DailyTip(
        dayNumber = 9,
        title = "Layla",
        description = "She is a student in the Rtawahist Darshan, specializing in Theoretical Astrology. Chronically sleep-deprived and of poor health as a result, Layla believes that \"The Stars' Blessing\" is the reason she wakes from sleepwalking to find her papers fully completed.",
        imageRes = com.example.genshin30days.R.drawable.layla
    ),
    DailyTip(
        dayNumber = 10,
        title = "Mavuika",
        description = "Bearing the Ancient Name Kiongozi and known by her divine name Haborym, she is the current God of War and Pyro Archon of The Seven, presiding over Natlan.",
        imageRes = com.example.genshin30days.R.drawable.mavuika
    ),
    DailyTip(
        dayNumber = 11,
        title = "Ningguang",
        description = "The Tianquan of the Liyue Qixing and owner of the floating Jade Chamber in the skies of Liyue, Ningguang is a mogul who shakes the very foundations of business circles. Even grabbing a few scraps from the documents she shreds from the Jade Chamber will gift one an invaluable fragment of her wisdom, enough to stay a step or two from one's peers.",
        imageRes = com.example.genshin30days.R.drawable.ningguang
    ),
    DailyTip(
        dayNumber = 12,
        title = "Tighnari",
        description = "Tighnari is the stern Chief Officer of the Forest Rangers and Collei's mentor. Despite his intelligence, he prefers to live a solitary life in the depths of Avidya Forest rather than in the ivory tower of Sumeru Akademiya.",
        imageRes = com.example.genshin30days.R.drawable.tighnari
    ),
    DailyTip(
        dayNumber = 13,
        title = "Kazuha",
        description = "A wandering samurai of the once-famed Kaedehara Clan with an ability to read the sounds of nature, Kazuha is a temporary crewmember of The Crux. Despite being burdened by the many happenings of his past, he still maintains an easygoing disposition.",
        imageRes = com.example.genshin30days.R.drawable.kazuha
    ),
    DailyTip(
        dayNumber = 14,
        title = "Hu Tao",
        description = "Hu Tao's antics and eccentricity belie her role as the 77th Director of the Wangsheng Funeral Parlor and her talent as a poet. Nevertheless, she treats the parlor's operations with utmost importance, and holds funeral ceremonies with the highest dignity and solemnity.",
        imageRes = com.example.genshin30days.R.drawable.hu_tao
    ),
    DailyTip(
        dayNumber = 15,
        title = "Zhongli",
        description = "A consultant of the Wangsheng Funeral Parlor, he is later revealed to be the Geo Archon, Morax, who has decided to experience the world from the perspective of a mortal.",
        imageRes = com.example.genshin30days.R.drawable.zhongli
    ),
    DailyTip(
        dayNumber = 16,
        title = "Klee",
        description = "The daughter of the intrepid and often quite destructive adventurer Alice, Klee takes after her mother in many ways, much to the dismay of the Knights of Favonius whom she has been entrusted to.",
        imageRes = com.example.genshin30days.R.drawable.klee
    ),
    DailyTip(
        dayNumber = 17,
        title = "Diona",
        description = "Despite being a bartender at the Cat's Tail, she loathes alcohol and will stop at nothing to ruin Mondstadt's wine industry — a feat easier said than done when her patrons absolutely love her drinks. She is the daughter of Draff, a hunter in Springvale.",
        imageRes = com.example.genshin30days.R.drawable.diona
    ),
    DailyTip(
        dayNumber = 18,
        title = "Venti",
        description = "He is a free-spirited, wine-loving bard of Mondstadt, belying his identity as Barbatos, the Anemo Archon.",
        imageRes = com.example.genshin30days.R.drawable.venti
    ),
    DailyTip(
        dayNumber = 19,
        title = "Qiqi",
        description = "Resurrected as a zombie by the adepti, she has ended up in Baizhu's care and now works at Bubu Pharmacy in Liyue Harbor.\n" +
                "\n" +
                "According to Zibai, Qiqi had her Three Deadly Selves severed, but unlike a complete process, only one damaged and incomplete self remains in her body. This fragment was likely shattered and later reassembled through adeptal magic, while the others are lost. The sigil on her forehead stabilizes what’s left of her soul, keeping her alive but leaving her with severe memory issues due to her incomplete state.",
        imageRes = com.example.genshin30days.R.drawable.qiqi
    ),
    DailyTip(
        dayNumber = 20,
        title = "Jean",
        description = "The older sister of Barbara, and a descendant of the prestigious Gunnhildr Clan, Jean is the Acting Grand Master of the Knights of Favonius. She is always busy handling unrest across Mondstadt and tirelessly working to maintain the City of Freedom.",
        imageRes = com.example.genshin30days.R.drawable.jean
    ),
    DailyTip(
        dayNumber = 21,
        title = "Sucrose",
        description = "An alchemist specializing in bio-alchemy, she also serves as an assistant for Albedo, the head alchemist of the Knights of Favonius.",
        imageRes = com.example.genshin30days.R.drawable.sucrose
    ),
    DailyTip(
        dayNumber = 22,
        title = "Chongyun",
        description = "Born with an excess of yang (positive) energy, Chongyun has become a highly effective exorcist in Liyue — so effective to the point where he hasn't seen a spirit himself, as they immediately flee when he approaches. This excessive yang energy also makes him particularly susceptible to heat and strong emotions, which has led to some rather unexpected results.",
        imageRes = com.example.genshin30days.R.drawable.chongyun
    ),
    DailyTip(
        dayNumber = 23,
        title = "Noelle",
        description = "Extremely strong and reliable, Noelle is considered to be \"the maid of all maids\" in the Knights of Favonius, with many thinking she has the ability to be everywhere all at once. She is stubborn, however, and willing to unnecessarily endanger her life at any moment to help someone. She has tried many times to join the ranks of the Knights of Favonius to accomplish her dream of becoming a full-fledged knight, but has fallen short every time so far.",
        imageRes = com.example.genshin30days.R.drawable.noelle
    ),
    DailyTip(
        dayNumber = 24,
        title = "Bennett",
        description = "An orphan discovered by an elderly adventurer in the Mare Jivari as a baby, Bennett was raised far from his native nation, Natlan, in Mondstadt's Adventurers' Guild. He is the one and only member of \"Benny's Adventure Team,\" as everyone else left the team after experiencing the constant misfortune that follows him.",
        imageRes = com.example.genshin30days.R.drawable.bennett
    ),
    DailyTip(
        dayNumber = 25,
        title = "Fischl",
        description = "She is an investigator for Mondstadt's Adventurers' Guild, accompanied by the night raven Oz. A daring adventurer with seemingly outlandish theories that happen to turn out to be true, she claims to hail from a world beyond Teyvat.",
        imageRes = com.example.genshin30days.R.drawable.fischl
    ),
    DailyTip(
        dayNumber = 26,
        title = "Xingqiu",
        description = "He is the second son of the Guild Manager of the Feiyun Commerce Guild, an influential group in Liyue, and is also a self-proclaimed practitioner of the Guhua Clan's arts. Also an avid reader, Xingqiu aims to be the embodiment of chivalry like the heroes from the books he reads; however, this belies his knack for mischief.",
        imageRes = com.example.genshin30days.R.drawable.xingqiu
    ),
    DailyTip(
        dayNumber = 27,
        title = "Beidou",
        description = "She is the captain of The Crux, a renowned crew in Liyue. Besides her capabilities as a fleet captain and her immense strength, many in Liyue know her for her lack of fear towards the Tianquan of the Liyue Qixing, Ningguang — a trait that the other appreciates, yet grows irritated by.",
        imageRes = com.example.genshin30days.R.drawable.beidou
    ),
    DailyTip(
        dayNumber = 28,
        title = "Barbara",
        description = "She is the deaconess of the Church of Favonius and a prominent \"idol\" after learning about them from the intrepid adventurer Alice. She is also the younger sister of the Acting Grand Master Jean.",
        imageRes = com.example.genshin30days.R.drawable.barbara
    ),
    DailyTip(
        dayNumber = 29,
        title = "Lisa",
        description = "A powerful mage recognized as Sumeru Akademiya's most distinguished graduate in 200 years, Lisa has since returned to Mondstadt to become the humble Librarian of the Knights of Favonius.",
        imageRes = com.example.genshin30days.R.drawable.lisa
    ),
    DailyTip(
        dayNumber = 30,
        title = "Kaeya",
        description = "Kaeya is the Cavalry Captain of the Knights of Favonius. He is held in high regard by the people of Mondstadt — even with all his eccentricities and secrets.",
        imageRes = com.example.genshin30days.R.drawable.kaeya
    ),
)

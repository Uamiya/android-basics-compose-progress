package com.example.genshinpractice.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.genshinpractice.R

data class Character(
    @param:StringRes val name: Int,
    @param:StringRes val element: Int,
    @param:DrawableRes val imageResourceId: Int,
    val description: String
)

val characters = listOf(
    Character(
        R.string.character_wanderer,
        R.string.element_anemo,
        R.drawable.my_love,
        description = "A wayfaring figure whose identity is a mystery. He dresses like a mountain ascetic, but he certainly does not act the part."
    ),

    Character(
        R.string.character_durin,
        R.string.element_pyro,
        R.drawable.durin,
        description = "A dragon created by the Hexenzirkel witch Andersdotter in the storybook world of Simulanka, initially likened after the original Durin in an attempt to write a new ending for the original's tale. Through the Art of Khemia, Durin was granted a synthetic human body by Albedo, which he used to integrate himself into Mondstadt society."
    ),
    Character(
        R.string.character_nahida,
        R.string.element_dendro,
        R.drawable.nahida,
        description = "As Lesser Lord Kusanali and the Dendro Archon, she strives to have a stronger presence in Sumeru now that she has been freed from her extensive confinement in the Sanctuary of Surasthana."
    ),
    Character(
        R.string.character_emergency_food,
        R.string.element_emergency_food,
        R.drawable.emergency_food,
        description = "Paimon is the deuteragonist of Genshin Impact. She is a quest-exclusive NPC who accompanies the Traveler throughout their adventure in Teyvat as their guide. She met the Traveler when the latter fished her out of the sea, after which she mentions she would have drowned if not saved by the Traveler. Despite her omnipresence in the story, marketing, and player communication, Paimon is something of an enigma with regard to the plot and Teyvat. Nothing is known about her life between the Cataclysm and prior to meeting the Traveler, nor what she was doing or what she was like prior to her arrival in Khaenri'ah, and even her basic nature is still unclear. It seems that even Paimon herself does not remember these details; she admits to Dr. Luneva that she isn't sure what her own species is, but is basically a human on a medical level. What is known according to herself is that she never encountered trouble, and the worst thing that ever happened was that she got 'super tired, got caught in some strange whirlpool and sucked out to sea', which was resolved when the Traveler fished her out.\n" +
                "\n" +
                "Kukulkan calls her an emissary, but who she is affiliated to, if anyone, is unclear given her severed ties to both Celestia and Khaenri'ah. However, she remains affected by any changes to Irminsul, which only affects those native to Teyvat.\n" +
                "\n" +
                "She is resistant to certain phenomena which would usually require a Vision or other elemental affinity to withstand, such as concentrated Ley Line energy and Abyssal contamination. When Mavuika stated that Paimon shouldn't accompany her and the Traveler to the final battle in the Night Kingdom, it was because the Abyss would likely make the non-combatant Paimon a target, not that the lethal levels of corruption would do any harm to her. Even without a Vision or any apparent elemental affinity, she is able to dive with the Traveler in Fontaine, and is shown speaking underwater.\n" +
                "\n" +
                "As a being of Celestia, Paimon is uniquely vulnerable to the energy emanating from the anti-Celestia weapon being created by Project Mistilteinn, which radiates from Snezhnograd and covers the Snezhnayan mainland. This energy field generally made her ill, until Mitya infused her with another form of energy that cancelled it out."
    ),
    Character(
        R.string.character_yanfei,
        R.string.element_pyro,
        R.drawable.yanfei,
        description = "One of the few half-illuminated-beasts who have not signed a contract with Rex Lapis, Yanfei nevertheless works for the betterment of Liyue as a premier legal advisor who values fairness."
    ),
    Character(
        R.string.character_amber,
        R.string.element_pyro,
        R.drawable.amber,
        description = "As the only remaining Outrider of the Knights of Favonius, she is always ready to help the citizens of Mondstadt — whether it be something simple or perhaps a more challenging task."
    ),
    Character(
        R.string.character_columbina,
        R.string.element_gydro,
        R.drawable.columbina,
        description = "Known as the Moon Goddess of Nod-Krai, Kuutar to the Frostmoon Scions, and formerly The Damselette, Third of the Fatui Harbingers, she was born into an unkind world and cast into solitude from the moment of her creation. Once a wanderer of looping paths and fading memories, she found her identity through the bonds she formed and the quiet hopes she claimed as her own. Though she bears many names, to those closest to her she is Columbina Hyposelenia—and she prefers it that way."
    ),
    Character(
        R.string.character_furina,
        R.string.element_gydro,
        R.drawable.furina,
        description =
            "Introduced as the flamboyant and overconfident Hydro Archon, Furina's theatrics are eventually revealed to be a carefully maintained public persona, which she later abandons in favor of living a humbler life as an actress and artistic consultant."
    ),
    Character(
        R.string.character_layla,
        R.string.element_crio,
        R.drawable.layla,
        description = "She is a student in the Rtawahist Darshan, specializing in Theoretical Astrology. Chronically sleep-deprived and of poor health as a result, Layla believes that \"The Stars' Blessing\" is the reason she wakes from sleepwalking to find her papers fully completed."
    ),
    Character(
        R.string.character_mavuika,
        R.string.element_pyro,
        R.drawable.mavuika,
        description = "Bearing the Ancient Name Kiongozi and known by her divine name Haborym, she is the current God of War and Pyro Archon of The Seven, presiding over Natlan."
    ),
    Character(
        R.string.character_ningguang,
        R.string.element_geo,
        R.drawable.ningguang,
        description = "The Tianquan of the Liyue Qixing and owner of the floating Jade Chamber in the skies of Liyue, Ningguang is a mogul who shakes the very foundations of business circles. Even grabbing a few scraps from the documents she shreds from the Jade Chamber will gift one an invaluable fragment of her wisdom, enough to stay a step or two from one's peers."
    ),
    Character(
        R.string.character_tighnari,
        R.string.element_dendro,
        R.drawable.tighnari,
        description = "Tighnari is the stern Chief Officer of the Forest Rangers and Collei's mentor. Despite his intelligence, he prefers to live a solitary life in the depths of Avidya Forest rather than in the ivory tower of Sumeru Akademiya."
    )
)
package com.example.teyvatguide

import androidx.annotation.DrawableRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class Location(
    val id: String,
    val name: String,
    @param:DrawableRes val imageRes: Int,
    val description: String
)

data class Region(
    val id: String,
    val name: String,
    @param:DrawableRes val backgroundRes: Int,
    val locations: List<Location>
)

// ВСЕ РЕГИОНЫ И ЛОКАЦИИ
val allRegions = listOf(
    Region(
        id = "mondstadt",
        name = "Mondstadt",
        backgroundRes = R.drawable.bg_m,
        locations = listOf(
            Location("m_1", "Brightcrown Mountains",
                imageRes = R.drawable.m_1,
                description = "A mountainous region north of Mondstadt City, best known for the storm-walled ruins of Old Mondstadt, later called Stormterror's Lair. Sheer cliffs and ruined towers shelter wind spirits and beasts, and the barrier of storms around the old city was said to be raised by Dvalin himself. Beyond the winds lies some of the wildest, most untouched scenery in the nation."
            ),
            Location("m_2", "Dragonspine",
                imageRes = R.drawable.m_2,
                description = "A snow-cursed mountain locked in eternal winter, where the deadly Sheer Cold forces travelers to seek warmth from fires and scarlet quartz. Beneath the ice lie the ruins of Sal Vindagnyr, a civilization destroyed by the falling dragon Durin, whose colossal corpse still rests in the snow. The mountain hides mysteries, murals and treasures that reward the bravest explorers."
            ),
            Location("m_3", "Galesong Hill",
                imageRes = R.drawable.m_3,
                description = "Rolling hills southeast of Mondstadt City, crowned by Windrise and the giant oak where the heroine Vennessa ascended. At Dadaupa Gorge, three hilichurl tribes clash in endless rivalry, while the Falcon Coast offers quiet views over the sea. It is a land of legends, windmills and gentle gales."
            ),
            Location("m_4", "Starfell Valley",
                imageRes = R.drawable.m_4,
                description = "The green heartland surrounding Mondstadt City, where the Traveler's journey through Teyvat begins. Starfell Lake, Springvale and the Whispering Woods fill its valleys, all watched over by the city of freedom on the hill. Gentle and welcoming, it is the first taste of Mondstadt's open skies."
            ),
            Location("m_5", "Windrest Peak",
                imageRes = R.drawable.m_5,
                description = "A windswept peak north of Cider Lake, revealed in version 6.5, centered on Dornman Port — Mondstadt's great commercial harbor. The winds here never rest, said to be held at bay by the god of the fallen temple, and above the mountain floats the hidden Temple of Space. Time trials, hidden chambers and the Fallen Vigil world boss reward thorough explorers."
            ),
            Location("m_6", "Windwail Highland",
                imageRes = R.drawable.m_6,
                description = "The western highlands of Mondstadt, home to the forbidden Wolvendom where the wolf spirit Andrius rules, and to Thousand Winds Temple's ancient ruins. Vineyards of Dawn Winery stretch across its foothills, feeding the nation's famous wine. Between beast and bottle lies the untamed side of the land of freedom."
            )
        )
    ),
    Region(
        id = "liyue",
        name = "Liyue",
        backgroundRes = R.drawable.bg_l,
        locations = listOf(
            Location("l_1", "Bishui Plain",
                imageRes = R.drawable.l_1,
                description = "The misty lowlands of northern Liyue, threaded by rivers and the reed-covered Dihua Marsh. The famous Wangshu Inn rises from a stone pillar, offering rest to travelers and a perfect vantage over the wetlands. Ancient paths through the marsh once connected Liyue with the lands to the north."
            ),
            Location("l_2", "Lisha",
                imageRes = R.drawable.l_2,
                description = "A rugged region southwest of Liyue Harbor, known for Lingju Pass, Dunyu Ruins and the stone forests of Cuijue Slope. Its rocks are rich with ores and older still with the memories of the Archon War. Geo energy pools in every crack and crevice of this land."
            ),
            Location("l_3", "Minlin",
                imageRes = R.drawable.l_3,
                description = "The towering mountain region of central Liyue, where the adepti dwell among the peaks of Jueyun Karst, Mt. Aozang and Mt. Hulao. Clouds part to reveal palaces of stone unreachable by ordinary mortals, and Qingyun Peak offers one of the grandest views in Teyvat. Those who climb high enough may hear the whispers of immortals."
            ),
            Location("l_4", "Qiongji Estuary",
                imageRes = R.drawable.l_4,
                description = "The northeastern coastal reaches of Liyue, embracing the Guili Plains with their ancient ruins, the shores of Yaoguang Shoal and the desert-like Sal Terrae. Here the great Guili Assembly of gods Guizhong and Morax once stood. Time and war have worn it to scattered stones, but its beauty remains."
            ),
            Location("l_5", "Sea of Clouds",
                imageRes = R.drawable.l_5,
                description = "The glittering heart of Liyue, home to the great harbor city of Liyue and the shadow of Mt. Tianheng. Every ship, shipment and Mora in Teyvat passes through its docks, making it the commercial capital of the world. By night, lantern light spills over the water like scattered stars."
            ),
            Location("l_6", "The Chasm",
                imageRes = R.drawable.l_6,
                description = "A vast mining region in western Liyue, once sealed off after a tragic incident until the miners were permitted to return. Its terraced pit scars the earth deeply, rich with crystal ore and older secrets. Beneath the surface, something far more ancient than ore waits to be uncovered."
            ),
            Location("l_7", "The Chasm: Underground Mines",
                imageRes = R.drawable.l_7,
                description = "The labyrinthine depths beneath the Chasm, where miners once braved collapsed tunnels and the mysterious Bedrock Keys. Patches of darkness here eat away at body and mind, and ruins of a forgotten age lie buried in the stone. Within its deepest hollows, the boundary between Teyvat and the Abyss grows thin."
            ),
            Location("l_8", "Chenyu Vale: Southern Mountain",
                imageRes = R.drawable.l_8,
                description = "The southern gateway to Chenyu Vale, added in version 4.4, where tea terraces climb mist-wrapped slopes and the Carp ghosts still linger. Ruins and springs speak of the mountain folk and the adepti who guarded this land. The air smells faintly of tea leaves and incense."
            ),
            Location("l_9", "Chenyu Vale: Upper Vale",
                imageRes = R.drawable.l_9,
                description = "The upper reaches of Chenyu Vale, where cascading rivers carve deep valleys and ancient bridges span the gorges. Hidden shrines and jade-lit springs dot the highland paths, guarding the secrets of the long-departed adepti. It is one of the most serene corners of all Liyue."
            ),
            Location("l_10", "Mt. Laixin",
                imageRes = R.drawable.l_10,
                description = "A mist-veiled peak rising within the Chenyu Vale highlands, wrapped in legend and floating incense. Its slopes shelter quiet shrines and rare herbs favored by healers and wanderers alike. On clear days, the summit offers a sweeping view over the vale's tea-covered ridges."
            )
        )
    ),
    Region(
        id = "inazuma",
        name = "Inazuma",
        backgroundRes = R.drawable.bg_i,
        locations = listOf(
            Location("i_1", "Enkanomiya",
                imageRes = R.drawable.i_1,
                description = "A sunken underworld realm far beneath Watatsumi Island, once home to the people of Byakuyakoku. Its halls are lit by the artificial sun Dainichi Mikoshi, which casts the land into cycles of Whitenight and Evernight. Isolated from the world above for ages, it developed a culture and history all its own."
            ),
            Location("i_2", "Kannazuka",
                imageRes = R.drawable.i_2,
                description = "The industrial heart of Inazuma, built around Tatarasuna and the great Mikage Furnace that forged the nation's weapons. The Kujou Encampment stands guard over its shores, a reminder of the long civil war. Crystallized Electro energy still crackles across its ravaged fields."
            ),
            Location("i_3", "Narukami Island",
                imageRes = R.drawable.i_3,
                description = "The main island of Inazuma, where the towering Inazuma City and the Grand Narukami Shrine stand. Ancient trees of Chinju Forest and the quiet lanes of Konda Village remember the land's many spirits. It is the political and cultural center of the Shogun's realm."
            ),
            Location("i_4", "Seirai Island",
                imageRes = R.drawable.i_4,
                description = "An island torn apart by relentless lightning storms, centered on Amakumo Peak where the sky roars without end. The ruined Asase Shrine is watched over by Neko, a cat who believes herself its guardian priestess. Broken earth hangs suspended over the sea, frozen mid-cataclysm."
            ),
            Location("i_5", "Tsurumi Island",
                imageRes = R.drawable.i_5,
                description = "A fog-shrouded island veiled in the grief of the Thunderbird Kanna Kapatcir, who once was worshipped here. The ruins of the vanished Kito people hold haunting memories of rituals both tender and terrible. Those who enter the mist may leave carrying echoes of a story long unfinished."
            ),
            Location("i_6", "Watatsumi Island",
                imageRes = R.drawable.i_6,
                description = "The sacred home of the Sangonomiya Clan and their Divine Priestess, glowing with coral and deep-sea light. The Watatsumi Shrine and the Sun & Moon lore of Orobashi define its culture, standing apart from the Shogun's rule. During the Vision Hunt Decree, this island became the heart of the resistance."
            ),
            Location("i_7", "Yashiori Island",
                imageRes = R.drawable.i_7,
                description = "An island scarred by the colossal skeleton of the serpent god Orobashi, whose final battle split the land at Musoujin Gorge. Fortifications line its shores, yet a lingering Tatarigami corrupts parts of its villages and fields. Its people fight daily against both enemy armies and the curse of their fallen god."
            )
        )
    ),
    Region(
        id = "sumeru",
        name = "Sumeru",
        backgroundRes = R.drawable.bg_s,
        locations = listOf(
            Location("s_1", "Ardravi Valley",
                imageRes = R.drawable.s_1,
                description = "The southern rainforest valley of Sumeru, home to the bustling trade port of Ormos and the quiet Vimara Village. Devantaka Mountain looms over the valley, hiding ruins of machines from ages past. Lian trades and river routes keep this green corner of Sumeru alive and connected."
            ),
            Location("s_2", "Ashavan Realm",
                imageRes = R.drawable.s_2,
                description = "The central rainforest realm surrounding Gandharva Ville, where the forest rangers guard the green frontier. Pardis Dhyai and the depths below shelter knowledge both wondrous and forbidden. The Aranara call its meadows home, though only children and dreamers may see them."
            ),
            Location("s_3", "Avidya Forest",
                imageRes = R.drawable.s_3,
                description = "The rainforest embracing Sumeru City, where the great tree holds the Akademiya's wisdom above the streets below. Giant glowing fungi and hidden hollows shelter the playful Aranara. It is the threshold between mortal learning and dreamlike wonder."
            ),
            Location("s_4", "Lokapala Jungle",
                imageRes = R.drawable.s_4,
                description = "The northern jungle stretching toward the desert's edge, anchored by the luminous giant tree of Mawtiyima Forest. Chatrakam Cave and the elegant Palace of Alcazarzaray hide secrets of the forest's forgotten past. Bayda Harbor faces the sea toward Fontaine, where ships dock at the rainforest's gateway."
            ),
            Location("s_5", "Lost Nursery",
                imageRes = R.drawable.s_5,
                description = "A secluded woodland of colossal mushrooms and soft glow, said to be a nursery tended by the Aranara. Its quiet paths feel like a dream half-remembered, sheltered from the withering blight. Few travelers stumble upon it, and fewer still forget it."
            ),
            Location("s_6", "Vanarana",
                imageRes = R.drawable.s_6,
                description = "The illusory dream village of the Aranara, which exists in two states — a real grove of plants and stone, and a dream realm blooming with impossible colors. In the dream version, Mahua flowers and playful spirits fill the paths. Only through the Aranyaka questline can travelers truly walk between the two worlds."
            ),
            Location("s_7", "Vissudha Field",
                imageRes = R.drawable.s_7,
                description = "An elevated basin of groves and clearings in the Sumeru rainforest, watched over by the Fane of Ashvattha. The flooded Apam Woods change with the weather, hiding secrets beneath rising waters. Ancient roots and the memories of the forest run deep here."
            ),
            Location("s_8", "Desert of Hadramaveth",
                imageRes = R.drawable.s_8,
                description = "The great northern desert, homeland of the Tanit tribes and the eternal dunes of the Sandbox of Mausim? It shelters the Eternal Oasis — the Orchard of Pairidaeza left behind by the Goddess of Flowers — and the volcanic Mt. Damavand. Sandstorms and buried ruins testify to civilizations swallowed by the sands."
            ),
            Location("s_9", "Hypostyle Desert",
                imageRes = R.drawable.s_9,
                description = "A dune sea dominated by the colossal Mausoleum of King Deshret, tomb and temple of the desert's fallen god. The Abdju Roads built in honor of the Goddess of Flowers weave beneath the sands. Its silence is broken only by the wind and the whispers of treasure hunters."
            ),
            Location("s_10", "Land of Lower Setekh",
                imageRes = R.drawable.s_10,
                description = "The rolling desert lowlands where the great Aaru Village stands, the largest refuge of the desert's people. The Dar al-Shifa clinic offers care to Eremite mercenaries and villagers alike. Life persists stubbornly here, between faith and hardship."
            ),
            Location("s_11", "Land of Upper Setekh",
                imageRes = R.drawable.s_11,
                description = "The harsher northern desert, where the Eye of the Sands and ancient watchtowers overlook endless dunes. Caravan routes once crossed its wastes, linking Sumeru's rainforest with distant lands. Now only the wind and the echoes of King Deshret's age remain."
            ),
            Location("s_12", "Gavireh Lajavard",
                imageRes = R.drawable.s_12,
                description = "A remote desert realm added in version 3.6, where the light of Khvarena glimmers over the sacred waters of Vourukasha Oasis. Ancient trials and the legacy of the fallen goddess fill its radiant hollows. It is a place where myth and memory blur together."
            ),
            Location("s_13", "Realm of Farakhkert",
                imageRes = R.drawable.s_13,
                description = "The northernmost desert of Sumeru, released alongside Gavireh Lajavard in version 3.6. Its dunes hide the Tunigi Hollow and ruins of civilizations devoted to forgotten gods. What remains is a land of shimmering anomalies and long-silenced prayers."
            )
        )
    ),
    Region(
        id = "fontaine",
        name = "Fontaine",
        backgroundRes = R.drawable.bg_f,
        locations = listOf(
            Location("f_1", "Belleau Region",
                imageRes = R.drawable.f_1,
                description = "The northern reaches of Fontaine, where the fishing village of Poisson clings to the water's edge. Dams, mills and waterwheels power the region's industries. Its canals and coastline showcase the quiet, working side of the nation of justice."
            ),
            Location("f_2", "Beryl Region",
                imageRes = R.drawable.f_2,
                description = "A coastal region in western Fontaine, home to the port of Lumidouce and dramatic cliffs carved by endless tides. Its windswept moors hide watchtowers and stories of old sailors. The sea and stone meet here in Fontaine's most rugged landscapes."
            ),
            Location("f_3", "Court of Fontaine Region",
                imageRes = R.drawable.f_3,
                description = "The capital region of Fontaine, centered on the Court of Fontaine and the Palais Mermonia where justice is deliberated. Cafés, opera houses and steam-driven trams give the city its unmistakable elegance. In the Opera Epiclese, drama and law share one stage."
            ),
            Location("f_4", "Erinnyes Forest",
                imageRes = R.drawable.f_4,
                description = "The forested heart of Fontaine, named after a legendary figure of its folklore, surrounding the sacred Fountain of Lucine. Ancient willows and crystal springs lend the woods a mystical calm. Beneath the serenity, the land remembers ancient truths about the waters."
            ),
            Location("f_5", "Fontaine Research Institute of Kinetic Energy Engineering Region",
                imageRes = R.drawable.f_5,
                description = "The highland of innovation, dominated by the great Research Institute of Kinetic Energy Engineering. Clockwork mekas, aerial transport lines and crackling machinery fill its skies. Here, science and ambition push Fontaine into the future — sometimes a little too fast."
            ),
            Location("f_6", "Liffey Region",
                imageRes = R.drawable.f_6,
                description = "The industrial northwestern coast of Fontaine, whose diving elevator leads down to the legendary Fortress of Meropide. Shipyards and workshops hum with activity along its shores. Beneath the waters lies the great underwater prison where debts are paid and secrets kept."
            ),
            Location("f_7", "Morte Region",
                imageRes = R.drawable.f_7,
                description = "A deep underwater abyss opened in version 4.6, where pressure and darkness guard ancient Remurian ruins. Strange currents and crumbling mosaics tell of a grandeur that predates Fontaine itself. It is the sea's quiet graveyard of history."
            ),
            Location("f_8", "Nostoi Region",
                imageRes = R.drawable.f_8,
                description = "The sunlit southern coast added in version 4.6, home to the charming town of Petrichor. Its shores overlook the submerged lands once belonging to the ancient kingdom of Remuria. Between vineyards and waves, memories of a drowned empire still surface."
            ),
            Location("f_9", "Sea of Bygone Eras",
                imageRes = R.drawable.f_9,
                description = "The vast underwater realm of Remuria, the ancient kingdom once ruled by King Remus. Sunken palaces and grand statues line its currents, where the concept of Fortuna shaped an entire civilization. Explorers who descend here walk through a lost golden age frozen beneath the waves."
            )
        )
    ),
    Region(
        id = "natlan",
        name = "Natlan",
        backgroundRes = R.drawable.bg_n,
        locations = listOf(
            Location("n_1", "Ancient Sacred Mountain",
                imageRes = R.drawable.n_1,
                description = "The great interior of the Great Volcano of Tollan, unveiled in version 5.5 through the World Quest Nahuatzin's Leap. Within lies the Sacred City of Tollan, the magnificent capital of the ancient dragon civilization of Natlan. Its halls of primal flame and phlogiston preserve the final legacy of the dragons."
            ),
            Location("n_2", "Atocpan",
                imageRes = R.drawable.n_2,
                description = "The volcanic highlands of Natlan crowned by the Skyfire Circlet, the rim from which travelers leap into the Great Volcano of Tollan. Fallingstar Fields and phlogiston vents mark its rugged trails. Heat, ash and ancient secrets define this dramatic land."
            ),
            Location("n_3", "Basin of Unnumbered Flames",
                imageRes = R.drawable.n_3,
                description = "The central basin of Natlan, home to the Stadium of the Sacred Flame where warriors gather for the great Pilgrimage. Every tribe sends its champions here to prove their worth. The flame that burns within is both a symbol and a promise."
            ),
            Location("n_4", "Coatepec Mountain",
                imageRes = R.drawable.n_4,
                description = "A mountainous jungle named for the great serpent, home to the Scions of the Canopy tribe. Cliffside dwellings and vine-choked ruins hide among its slopes. It is a land of agility, where climbing and flight are a way of life."
            ),
            Location("n_5", "Easybreeze Holiday Resort",
                imageRes = R.drawable.n_5,
                description = "A sunny holiday resort unveiled in version 5.8, built as a tropical getaway in the heart of Natlan. Beaches, rides and bright festival decorations replace the usual volcanic heat. A rare pocket of pure vacation in the land of war and fire."
            ),
            Location("n_6", "Ochkanatlan",
                imageRes = R.drawable.n_6,
                description = "The ruined city of an ancient dragon-lord, shrouded in ash and mystery at the edge of Natlan. Its decaying towers and halls recall the age when dragons, not humans, ruled the land. Venturing inside means stepping into a story of pride, downfall and old debts."
            ),
            Location("n_7", "Quahuacan Cliff",
                imageRes = R.drawable.n_7,
                description = "Lofty cliffs where floating islands drift on the wind, belonging to the aerial territory of the Flower-Feather Clan. Riders leap between sky-lit ledges with the grace of birds. From its highest points, all of Natlan seems to burn gold at sunset."
            ),
            Location("n_8", "Tequemecan Valley",
                imageRes = R.drawable.n_8,
                description = "A vast canyon valley where echoes roll between towering rock walls, home of the Children of Echoes. Mineral veins glitter within its stone depths. Sound itself seems alive in this land, shaping both legend and daily life."
            ),
            Location("n_9", "Tezcatepetonco Range",
                imageRes = R.drawable.n_9,
                description = "A spectacular range of floating rock islands high above Natlan, home to the Flower-Feather Clan. Its sky-bridges and wind currents demand both courage and trust. Only those who learn to ride the air may call it home."
            ),
            Location("n_10", "Toyac Springs",
                imageRes = R.drawable.n_10,
                description = "The coastal land of steaming hot springs, home to the People of the Springs. Warm pools, sandy shores and gentle waves offer rest between battles. Here, Natlan shows its softer, sunlit side."
            )
        )
    ),
    Region(
        id = "nodkrai",
        name = "Nod-Krai",
        backgroundRes = R.drawable.bg_nk,
        locations = listOf(
            Location("nk_1", "Ashveil Peak",
                imageRes = R.drawable.nk_1,
                description = "A moonlit highland revealed in Luna IV, crowned by the Special Territory Research Institute. Somewhere beneath its cliffs lies the domain of the Fatui's second Harbinger. Frost, science and danger meet on these quiet peaks."
            ),
            Location("nk_2", "Dunanna Pit",
                imageRes = R.drawable.nk_2,
                description = "A rugged excavation scar in Nod-Krai's borderlands, where old mining works cut deep into the earth. Windswept ledges above the pit hide puzzles, chests and quiet views over the borderland sea. It is a reminder that even the north's solitude has its industry."
            ),
            Location("nk_3", "Hiisi Island",
                imageRes = R.drawable.nk_3,
                description = "The sacred island of the Frostmoon Scions, devotees of the moon whose faith stretches back beyond memory. The great Pillar of Embla rises at its heart, tying the land to ancient lunar mysteries. Its night skies are among the most beautiful in all Teyvat."
            ),
            Location("nk_4", "Lempo Isle",
                imageRes = R.drawable.nk_4,
                description = "The largest and liveliest isle of Nod-Krai, home to Nasha Town and the famous Clink-Clank Krumkake Craftshop. Blue Amber Lake glows softly at its heart, and the Adventurers' Guild welcomes newcomers. It is the true gateway to the borderlands."
            ),
            Location("nk_5", "Paha Isle",
                imageRes = R.drawable.nk_5,
                description = "A somber isle in the Nod-Krai archipelago, known for the eerie Final Night Cemetery on its shores. Silence hangs heavier here than anywhere else in the borderlands. Those who visit often leave with more questions than answers."
            ),
            Location("nk_6", "Voidsea Outlook",
                imageRes = R.drawable.nk_6,
                description = "A cliffside lookout added in Luna IV, where the Statues of the New Moon gaze over the endless void sea. The boundary between sky and water dissolves at the horizon. Pilgrims and wanderers alike come here to feel the moon's presence."
            ),
            Location("nk_7", "Wavechaser Plain",
                imageRes = R.drawable.nk_7,
                description = "A windswept coastal plain along the northern shores of Nod-Krai, opened together with Voidsea Outlook. The mysterious waters of Amsvartnir lap at its edges. Wind, waves and old borderland trails define this quiet stretch of coast."
            ),
            Location("nk_8", "Dark Side of the Moon",
                imageRes = R.drawable.nk_8,
                description = "A twilight expanse revealed in Luna V, where the moon's shadow lies longest over the land. Ancient stone circles like the Nuur Stone Circle hint at forgotten lunar rites. It is Nod-Krai's most mysterious frontier — literally in shadow."
            ),
            Location("nk_9", "Lunar Highlands",
                imageRes = R.drawable.nk_9,
                description = "Silvery highlands bathed in unbroken moonlight among the newest corners of Nod-Krai. Open plains and glowing terrain give the landscape an otherworldly calm. Under the moon, even the grass seems to remember."
            ),
            Location("nk_10", "Moontide Sea",
                imageRes = R.drawable.nk_10,
                description = "The lunar-touched sea bordering Nod-Krai, crossed by swift transit lanes leading to the Dark Side of the Moon. Its tides answer the moon above rather than any ordinary wind. Sailing here feels less like travel and more like drifting between worlds."
            )
        )
    ),
    Region(
        id = "khaenriah",
        name = "Khaenri'ah",
        backgroundRes = R.drawable.bg_k,
        locations = listOf(
            Location("k_1", "Destroyed Nation",
                imageRes = R.drawable.k_1,
                description = "A godless underground nation annihilated five hundred years ago in the Cataclysm. Its people, cursed with immortality, were scattered across Teyvat — among them the Abyss Order and Dainsleif, the Twilight Sword. Its ruins and legacy still echo through every chapter of Teyvat's history."
            )
        )
    ),
    Region(
        id = "snezhnaya",
        name = "Snezhnaya",
        backgroundRes = R.drawable.bg_sn,
        locations = listOf(
            Location("sn_1", "Everfrozen Earth",
                imageRes = R.drawable.sn_1,
                description = "The heart of Snezhnaya, centered on the great capital of Snezhnograd with its Zapolyarny Palace, seat of the Tsaritsa. The Central Station of the nation's sprawling railways beats like an iron titan's heart. Fatui headquarters, the Northland Bank and the Korolevskiy Theater give the city its frost-bound grandeur."
            ),
            Location("sn_2", "Fellfrost Peak",
                imageRes = R.drawable.sn_2,
                description = "A harsh, mostly barren peak in southeastern Snezhnaya, home to Tidesong Cavern, the sealed House of Hesperides and the city of Svetloledovka. Traversal here is famously unforgiving, and the Eye of Graeae must be used to forge Prime Ice constructs. Deep lore of the Snegoviks rests beneath its frozen walls."
            ),
            Location("sn_3", "Flamefeather Valley",
                imageRes = R.drawable.sn_3,
                description = "An underground valley unlike any other in Snezhnaya, glowing with an autumn-red aesthetic instead of endless snow. Reached only through special means, it centers on the town of Okurov. Its warm colors amid the eternal winter make it one of the most striking places in the nation."
            ),
            Location("sn_4", "Novokitezhgrad",
                imageRes = R.drawable.sn_4,
                description = "An underground crystal city added in version 7.2, populated not by humans but by fae. Its glittering halls include Downtown Novokitezhgrad, the Kresnik Kristall Mines, the Crystal-Tree Grotto and the Port of Belovodye. A world quest invites travelers to aid the mysterious overseer of this hidden realm."
            ),
            Location("sn_5", "Volkodlak Tundra",
                imageRes = R.drawable.sn_5,
                description = "The southern gateway of Snezhnaya, the first land travelers cross after leaving Nod-Krai. The town of Sretomorozsk, the dawn-watching Rankova Zorya and the Huntsman's Cabin mark its snowy trails. Fierce volkodlak brutes roam the tundra, testing every wanderer who passes through."
            ),
            Location("sn_6", "White Birch Snowgrave",
                imageRes = R.drawable.sn_6,
                description = "The northernmost expanse of Snezhnaya, where the majestic Pale Crown Palace rivals even the Zapolyarny in importance. The pilgrimage route to the Sacred Gorge winds through its snows, tied to the legacy of the Belyi Tsar, the first Cryo Archon. It is the quiet epicenter of the nation's oldest mysteries."
            ),
            Location("sn_7", "Wingspan Peak",
                imageRes = R.drawable.sn_7,
                description = "A colossal peak thrust skyward like a great wing, opened in version 7.2 at Snezhnaya's eastern edge. Beneath it lie the ruins of Old Kitezhgrad, the city blighted by ancient kristall, and surface paths rich with the history of the first Cryo Archon. Its underground and overworld form one of the region's deepest explorations."
            )
        )
    )
)


// ViewModel (UDF)
class TeyvatViewModel : ViewModel() {
    var selectedRegionId by mutableStateOf<String?>(null)
        private set
    var selectedLocationId by mutableStateOf<String?>(null)
        private set

    fun selectRegion(regionId: String) {
        selectedRegionId = regionId
        selectedLocationId = null
    }
    fun selectLocation(locationId: String) {
        selectedLocationId = locationId
    }
    fun clearSelection() {
        selectedRegionId = null
        selectedLocationId = null
    }
    fun clearLocation() {
        selectedLocationId = null
    }
}
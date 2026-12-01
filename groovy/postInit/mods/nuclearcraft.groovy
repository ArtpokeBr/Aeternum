//Rock Crusher: the Pack's Stones =================================================================

//NuclearCraft only crushes Granite, Diorite, Andesite and Soulless Sandstone. These add the other
//stones that generate in the pack, plus E2EE's Twilight Forest and Thaumic Augmentation recipes.
//NuclearCraft ships its own GroovyScript compat (nc/integration/groovyscript in its jar).
//Inputs are single items, not ore dicts: stoneBasalt also holds Fossils' Volcanic Rock, which gets its own recipe.

def chance(stack, int percent) {
    return mods.nuclearcraft.ChanceItemIngredient.create(stack, percent)
}

//Each output is [stack, chance %] or null for an empty slot
def crush(List inputs, List outputs) {
    def products = outputs.collect { it == null ? null : chance(it[0], it[1]) }
    for (input in inputs) {
        mods.nuclearcraft.rock_crusher.addRecipe(input, products[0], products[1], products[2], 1.0d, 1.0d)
    }
}

def calcium = item('rockhounding_chemistry:chemical_dusts', 23)
def potassium = item('rockhounding_chemistry:chemical_dusts', 41)
def titanium = item('rockhounding_chemistry:chemical_dusts', 50)
def osmium = item('rockhounding_chemistry:chemical_dusts', 38)
def magnesium = item('nuclearcraft:dust', 7)
def graphite = item('nuclearcraft:dust', 8)
def manganese = item('nuclearcraft:dust', 11)
def crushedDiamond = item('nuclearcraft:gem_dust', 0)
def crushedRhodochrosite = item('nuclearcraft:gem_dust', 1)
def crushedQuartz = item('nuclearcraft:gem_dust', 2)
def crushedFluorite = item('nuclearcraft:gem_dust', 5)
def crushedEndStone = item('nuclearcraft:gem_dust', 11)
def crushedDysprholminite = item('nuclearcraft:gem_dust', 14)
def calciumSulfate = item('nuclearcraft:compound', 0)
def silica = item('nuclearcraft:compound', 19)
def ironDust = item('thermalfoundation:material', 0)
def goldDust = item('thermalfoundation:material', 1)
def copperDust = item('thermalfoundation:material', 64)
def aluminumDust = item('thermalfoundation:material', 68)
def obsidianDust = item('thermalfoundation:material', 770)
def sulfur = item('thermalfoundation:material', 771)

//Marble: Astral Sorcery, Project Red (marble caves), Chisel (raw)
crush([item('astralsorcery:blockmarble'), item('projectred-exploration:stone'), item('chisel:marble2', 7)],
    [[calcium * 2, 40], [magnesium * 2, 30], [crushedQuartz, 20]])

//Limestone: Chisel (raw), Atum
crush([item('chisel:limestone2', 7), item('atum:limestone')],
    [[calcium * 2, 50], [magnesium, 25], [calciumSulfate, 20]])

//Alabaster is gypsum
crush([item('atum:alabaster')],
    [[calciumSulfate * 2, 60], [calcium, 30], [sulfur, 20]])

//Porphyry copper deposits
crush([item('atum:porphyry')],
    [[copperDust * 2, 30], [aluminumDust, 30], [crushedQuartz, 40]])

//Basalt: Project Red (volcanoes), Chisel (raw), Nether Backport (Basalt Deltas). Titanium stands for ilmenite.
crush([item('projectred-exploration:stone', 3), item('chisel:basalt2', 7), item('nb:basalt')],
    [[magnesium * 2, 40], [ironDust * 2, 30], [titanium, 15]])

crush([item('nb:black_stone')],
    [[manganese * 2, 30], [crushedQuartz, 40], [sulfur, 30]])

crush([item('nb:gilded_blackstone')],
    [[goldDust * 2, 50], [manganese * 2, 30], [crushedQuartz, 40]])

crush([item('quark:jasper')],
    [[crushedQuartz * 2, 50], [ironDust, 40], [crushedRhodochrosite, 20]])

crush([item('quark:slate'), item('rustic:slate')],
    [[aluminumDust * 2, 30], [graphite, 30], [crushedQuartz, 30]])

//Deeper Depths keeps its stones in one block: Tuff is meta 0, Calcite meta 5
crush([item('deeperdepths:stone', 0)],
    [[silica * 2, 40], [aluminumDust, 30], [potassium, 20]])

crush([item('deeperdepths:stone', 5)],
    [[calcium * 2, 60], [crushedFluorite, 20], null])

crush([item('fossil:volcanic_rock')],
    [[obsidianDust * 2, 40], [sulfur, 40], [magnesium, 20]])

crush([item('railcraft:abyssal_stone')],
    [[magnesium * 2, 30], [ironDust, 30], [crushedDysprholminite, 15]])

crush([item('railcraft:quarried_stone')],
    [[calcium * 2, 40], [aluminumDust, 30], [crushedQuartz, 30]])

//Twilight Forest structure blocks (E2EE's table and chances; items missing from the pack swapped)
def salt = item('rockhounding_chemistry:chemical_items', 3)
def clayDust = item('ic2:dust', 1)
def borax = item('nuclearcraft:compound', 7)
def alugentum = item('nuclearcraft:compound', 11)
def tfRecycle = { List inputs, first, second, third ->
    crush(inputs, [[first, 80], [second, 30], [third, 10]])
}

tfRecycle([item('twilightforest:castle_brick', 3), item('twilightforest:castle_pillar', 0), item('twilightforest:castle_pillar', 1)],
    salt, crushedQuartz, item('astralsorcery:itemusabledust', 1))
tfRecycle((0..2).collect { item('twilightforest:deadrock', it) },
    clayDust, graphite, obsidianDust)
tfRecycle([0, 1, 2, 4, 5].collect { item('twilightforest:castle_brick', it) } + [2, 3].collect { item('twilightforest:castle_pillar', it) },
    salt, crushedQuartz, item('thermalfoundation:material', 69))
tfRecycle((0..7).collect { item('twilightforest:maze_stone', it) },
    osmium, manganese, obsidianDust)
tfRecycle((0..3).collect { item('twilightforest:underbrick', it) },
    clayDust, item('thermalfoundation:material', 772), item('nuclearcraft:dust', 3))

//Rune dust in the rune brick's colour: Pink, Blue, Yellow, Purple
[0: 6, 1: 11, 2: 4, 3: 10].each { brick, rune ->
    tfRecycle([item('twilightforest:castle_rune_brick', brick)],
        item('randomthings:runedust', rune), item('thermalfoundation:material', 72), calciumSulfate)
}

tfRecycle([item('twilightforest:aurora_block')], borax, item('botania:manaresource', 23), alugentum)
tfRecycle([item('twilightforest:aurora_pillar')], borax, crushedDiamond, alugentum)

//Thaumic Augmentation Emptiness stones: Void Stone, Tainted Void Stone, Tainted Void Stone Soil
def vitium = item('thaumcraft:crystal_essence').withNbt(['Aspects': [['key': 'vitium', 'amount': 1]]])
crush([item('thaumicaugmentation:stone', 0)],
    [[obsidianDust, 80], [crushedEndStone, 20], [item('actuallyadditions:item_dust', 7), 10]])
crush([item('thaumicaugmentation:stone', 1)],
    [[obsidianDust, 80], [crushedEndStone, 20], [vitium, 10]])
crush([item('thaumicaugmentation:stone', 2)],
    [[obsidianDust, 80], [crushedEndStone, 30], [vitium, 10]])

//=================================================================================================

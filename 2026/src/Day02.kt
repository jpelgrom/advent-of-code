fun main() {
    println(partOne())
    println(partTwo())
}

private fun partOne(): Int {
    var atWaypoint = START
    var distance = 0
    INPUT.forEach { char ->
        distance += distanceBetween(atWaypoint, char)
        atWaypoint = char
    }
    return distance
}

private fun partTwo(): Int {
    val inputCounts = INPUT.toSet().associateWith { char -> INPUT.count { it == char } }.toMutableMap()
    var atWaypoint = START
    var distance = 0
    while (inputCounts.isNotEmpty()) {
        val largestDistance = inputCounts.maxBy { distanceBetween(atWaypoint, it.key) }

        // Initial distance
        distance += distanceBetween(atWaypoint, largestDistance.key)
        atWaypoint = largestDistance.key
        var waypointCount = largestDistance.value - 1

        // Next counts each have the max distance
        while (waypointCount > 0) {
            distance += 6
            waypointCount--
        }
        inputCounts.remove(largestDistance.key)
    }
    return distance
}

private fun distanceBetween(start: Char, end: Char): Int {
    val startIndex = LAYOUT.indexOf(start)
    val endIndex = LAYOUT.indexOf(end, startIndex + 1)
    return endIndex - startIndex
}

private const val START = 'r'
private const val LAYOUT = "roygbvroygbv"
private const val INPUT =
    "rvgovgoggygrgovoogogoygoryryorgyyrrgoygggrvrrvroggrgyrgvoggrygroggrygovrogorggvvoorrggoggrvgoogrggrvyororroovrgvrgroggoyogggvorggyvrovyrrgrorvygggrgvrrgrgroggvvoggyvvrygrogygyyooyvgggogoggygrorooyogrvrggvrrggorogryorrrggogrrrrvyvrrorrrogoygvggvogorgrrvogygroyrygrvooggrrovvoryvorggvyyyrorrgyoorrorrgvrvoggroorovggrgvgrvrgorryogoygvvgoyrrorgrvgyvogorygyrgoorovorgrrrrroyggrvrggyggorgrorgrogvgrrgyrvvygrgyorororggrvyvyooorgggrrygryvoogygggrrryvoyorvvyrgrvogrgggggggovorgvrroyvgvorrrryggogryyoogvyogyrvrrrooogrvorgyogroyoroogroyvgvygovooggrrrrrovrrorggvrggggggyvyvgggoororoorryrgyrgrrvrygogoyggorgyrvgorrrgorgrggoogyyyvgyoroyyyroyogrrvrrggryryyoygogyygrrvrvgrororogvrgggyyvvoovyoryrgooyvyrooyvvogyvrgrrorovygovyoyovygygoygyvgyrvgryorvgrgyvyoogrryyrvrvgrrvrgogorrooooggroryyrgrvyogorrgyyyroyoooorvrooryvogororovyrgyovyggoorrrvgroororgvrvygrgoryrggyoggoggyroogvygooyoggorgovvvoorogvvrogrygrrvgyggorogryrogrovrgrgogygrvyggvyogrgrgogggygoorggovg"
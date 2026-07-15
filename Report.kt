object Report {

    fun print(

        images: List<ImageFile>,

        duplicates: Map<String, List<ImageFile>>

    ) {

        println("Scanning Photos...\n")

        println("Found duplicates\n")

        duplicates.values.forEach {

            group ->

            group.forEach {

                println(it.name)

            }

            println()

        }

        println("----------------------------")

        println()

        println("Images scanned : ${images.size}")

        println("Duplicate groups : ${duplicates.size}")

    }

}

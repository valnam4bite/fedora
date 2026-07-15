fun main() {

    val folder = SampleImages.load()

    val scanner = Scanner()

    val images = scanner.scan(folder)

    val finder = DuplicateFinder()

    val duplicates = finder.find(images)

    Report.print(

        images,

        duplicates

    )

}

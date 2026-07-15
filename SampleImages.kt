object SampleImages {

    fun load(): Folder {

        val folder = Folder("Photos")

        folder.images.add(
            ImageFile(
                "beach.jpg",
                "A1B2"
            )
        )

        folder.images.add(
            ImageFile(
                "vacation001.jpg",
                "A1B2"
            )
        )

        folder.images.add(
            ImageFile(
                "family.png",
                "CC91"
            )
        )

        folder.images.add(
            ImageFile(
                "IMG_9321.png",
                "CC91"
            )
        )

        folder.images.add(
            ImageFile(
                "cat.jpg",
                "77AA"
            )
        )

        folder.images.add(
            ImageFile(
                "tree.jpg",
                "9911"
            )
        )

        folder.images.add(
            ImageFile(
                "lake.jpg",
                "3322"
            )
        )

        folder.images.add(
            ImageFile(
                "night.jpg",
                "4433"
            )
        )

        return folder

    }

}

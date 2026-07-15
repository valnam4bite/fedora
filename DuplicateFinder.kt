class DuplicateFinder {

    fun find(images: List<ImageFile>): Map<String, List<ImageFile>> {

        return images.groupBy {

            it.hash

        }.filter {

            it.value.size > 1

        }

    }

}

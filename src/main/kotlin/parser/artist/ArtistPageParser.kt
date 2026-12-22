package parser.artist


import kotlinx.serialization.json.JsonElement
import model.ArtistPage

object ArtistPageParser {

    fun parse(
        root: JsonElement,
        artistId: String
    ): ArtistPage {

        val header =
            ArtistHeaderParser.parse(
                root,
                artistId
            )

        val topSongsSection = // Changed or Updated
            ArtistTopSongsParser.parseSection(root) // Changed or Updated

        val albums =
            ArtistAlbumsParser.parse(root)

        val singles =
            ArtistSinglesParser.parse(root)

        val artistFansAlsoLike =
            ArtistFansAlsoLikeParser.parse(root)

        val videos =
            ArtistVideosParser.parse(root)

        return ArtistPage(
            header = header,
            topSongs = topSongsSection.songs, // Changed or Updated
            topSongsEndpoint = topSongsSection.showAllEndpoint, // Changed or Updated
            albums = albums,
            singles = singles,
            fansAlsoLike = artistFansAlsoLike,
            videos = videos
        )
    }
}
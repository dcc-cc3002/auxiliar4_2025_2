package users

import videos.Video

/**
 * This class represents a premium user account in the platform.
 *
 * @param username the username of the user.
 */
class PremiumUser(username: String) extends AbstractUser(username) {

  /* The list of videos downloaded by the user. */
  private var downloadedVideos: Set[Video] = Set[Video]()

  /** Returns the list of downloaded videos by the user.
   *
   * @return the list of downloaded videos by the user.
   */
  def getDownloadedVideos: Set[Video] = downloadedVideos

  /** Downloads a video from the platform.
   *
   * @param video the video to download.
   */
  def downloadVideo(video: Video): Unit = downloadedVideos += video
}

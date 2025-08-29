package users

import videos.Video

/**
 * This trait represents a user account in the platform.
 */
trait Account {

  /** Returns the username of the user.
   *
   * @return the username of the user.
   */
  def getUsername: String

  /** Writes a comment on a video.
   *
   * @param video the video to comment on.
   * @param comment the comment to write.
   */
  def writeComment(video: Video, comment: String): Unit

  /** Likes a video.
   *
   * @param video the video to like.
   */
  def likeVideo(video: Video): Unit
}
package users

import videos.Video

/**
 * This abstract class represents a user account in the platform.
 *
 * @param username the username of the user.
 */
abstract class AbstractAccount(username: String) extends Account {

  def getUsername: String = username

  def likeVideo(video: Video): Unit = video.like(this)

  def writeComment(video: Video, comment: String): Unit = video.addComment(this, comment)
}
package users

import app.ITube
import videos.Video

/**
 * This class represents a content creator account in the platform.
 *
 * @param username the username of the user.
 */
class ContentCreator(username: String) extends AbstractAccount(username) {

  /** The list of subscribers of the content creator. */
  private var subscribers: Set[User] = Set[User]()

  /** Returns the list of subscribers of the content creator.
   *
   * @return the list of subscribers of the content creator.
   */
  def getSubscribers: Set[User] = subscribers

  /** Uploads a video to the platform.
   *
   * @param video the video to upload.
   * @param app the app to upload the video to.
   */
  def uploadVideo(video: Video, app: ITube): Unit = app.addVideo(video)

  /** Deletes a video from the platform.
   *
   * @param video the video to delete.
   * @param app the app to delete the video from.
   */
  def deleteVideo(video: Video, app: ITube): Unit = app.deleteVideo(video)

  /** Returns the number of subscribers of the content creator.
   *
   * @return the number of subscribers of the content creator.
   */
  def addSubscriber(user: User): Unit = subscribers += user
}
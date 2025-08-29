package users

/**
 * This trait represents a user in the platform.
 */
trait User {

  /** Returns the list of subscriptions of the user.
   *
   * @return the list of subscriptions of the user.
   */
  def getSubscriptions: Set[ContentCreator]

  /** Subscribes to a content creator.
   *
   * @param creator the content creator to subscribe to.
   */
  def subscribeTo(creator: ContentCreator): Unit
}

package users

/**
 * This abstract class represents a user account in the platform.
 * @param username the username of the user.
 */
abstract class AbstractUser(username: String) extends AbstractAccount(username) with User {

  /** The list of subscriptions of the user. */
  private var subscriptions: Set[ContentCreator] = Set[ContentCreator]()

  def getSubscriptions: Set[ContentCreator] = subscriptions

  def subscribeTo(creator: ContentCreator): Unit = {
    subscriptions += creator
    creator.addSubscriber(this)
  }
}

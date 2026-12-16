package leetcode.linked_list.lc_0355_design_twitter.java;

// Problem: Design Twitter
// Approach 2/3: 2 Approaches in Java: Push-Based and Pull-Based with Detailed Explanation
// Source: https://leetcode.com/problems/design-twitter/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #355 - Design Twitter (Medium)
 *
 * Design a simplified version of Twitter where users can post tweets, follow/unfollow another user, and is
 * able to see the 10 most recent tweets in the user's news feed.
 *
 * Implement the Twitter class:
 *
 * - Twitter() Initializes your twitter object.
 *
 * - void postTweet(int userId, int tweetId) Composes a new tweet with ID tweetId by the user userId. Each
 * call to this function will be made with a unique tweetId.
 *
 * - List<Integer> getNewsFeed(int userId) Retrieves the 10 most recent tweet IDs in the user's news feed.
 * Each item in the news feed must be posted by users who the user followed or by the user themself. Tweets
 * must be ordered from most recent to least recent.
 *
 * - void follow(int followerId, int followeeId) The user with ID followerId started following the user with
 * ID followeeId.
 *
 * - void unfollow(int followerId, int followeeId) The user with ID followerId started unfollowing the user
 * with ID followeeId.
 *
 * Example 1:
 *
 * Input
 * ["Twitter", "postTweet", "getNewsFeed", "follow", "postTweet", "getNewsFeed", "unfollow", "getNewsFeed"]
 * [[], [1, 5], [1], [1, 2], [2, 6], [1], [1, 2], [1]]
 * Output
 * [null, null, [5], null, null, [6, 5], null, [5]]
 *
 * Explanation
 * Twitter twitter = new Twitter();
 * twitter.postTweet(1, 5); // User 1 posts a new tweet (id = 5).
 * twitter.getNewsFeed(1);  // User 1's news feed should return a list with 1 tweet id -> [5]. return [5]
 * twitter.follow(1, 2);    // User 1 follows user 2.
 * twitter.postTweet(2, 6); // User 2 posts a new tweet (id = 6).
 * twitter.getNewsFeed(1);  // User 1's news feed should return a list with 2 tweet ids -> [6, 5]. Tweet id
 * 6 should precede tweet id 5 because it is posted after tweet id 5.
 * twitter.unfollow(1, 2);  // User 1 unfollows user 2.
 * twitter.getNewsFeed(1);  // User 1's news feed should return a list with 1 tweet id -> [5], since user 1
 * is no longer following user 2.
 *
 * Constraints:
 *
 * - 1 <= userId, followerId, followeeId <= 500
 *
 * - 0 <= tweetId <= 10^4
 *
 * - All the tweets have unique IDs.
 *
 * - At most 3 * 10^4 calls will be made to postTweet, getNewsFeed, follow, and unfollow.
 *
 * - A user cannot follow himself.
 */
public class Solution0355_DesignTwitter_Approach2 {
    class Tweet{
        private int tweetId;
        private int timestamp;
    
        public Tweet(int tweetId, int timestamp){
            this.tweetId = tweetId;
            this.timestamp = timestamp;
        }
    
        public int getTweetId(){
            return this.tweetId;
        }
    
        public int getTimestamp(){
            return this.timestamp;
        }
    }
    
    class User{
        private int userId;
        private Set<User> following;
        private Set<User> followers;
        private LinkedList<Tweet> tweets;
        private LinkedList<Tweet> newsFeedCache;
    
        public User(int userId){
            this.userId = userId;
            this.following = new HashSet<>();
            this.followers = new HashSet<>();
            this.tweets = new LinkedList<>();
            this.newsFeedCache = new LinkedList<>();
        }
    
        public Set<User> getFollowing(){
            return this.following;
        }
    
        public void addFollowee(User followee){
            this.following.add(followee);
        }
    
        public void removeFollowee(User followee){
            this.following.remove(followee);
        }
    
        public Set<User> getFollowers(){
            return this.followers;
        }
    
        public void addFollower(User follower){
            this.followers.add(follower);
        }
    
        public void removeFollower(User follower){
            this.followers.remove(follower);
        }
    
        public LinkedList<Tweet> getTweets(){
            return this.tweets;
        }
    
        public Tweet postTweet(int tweetId, int timestamp){
            Tweet new_tweet = new Tweet(tweetId, timestamp);
    
            // Add the new tweet to the front of the user's tweet list (most recent first)
            this.tweets.addFirst(new_tweet);
        
            return new_tweet;
        }
    
        public LinkedList<Tweet> getNewsFeedCache(){
            return this.newsFeedCache;
        }
    
        public void addTweetIntoCache(Tweet tweet){
            this.newsFeedCache.addFirst(tweet);
        }
    
        /**
        * Merges a list of tweets from a followee into the existing cached news feed,
        * maintaining descending order based on timestamp (latest first).
        */
        public void mergeTweetsIntoCache(LinkedList<Tweet> followee_tweets){
            LinkedList<Tweet> merged_list = new LinkedList<>();
    
            Iterator<Tweet> it1 = this.newsFeedCache.iterator();
            Iterator<Tweet> it2 = followee_tweets.iterator();
    
            Tweet t1 = it1.hasNext() ? it1.next() : null;
            Tweet t2 = it2.hasNext() ? it2.next() : null;
    
            while(t1 != null || t2 != null){
                if(t2 == null || (t1 != null && t1.getTimestamp() >= t2.getTimestamp())){
                    merged_list.add(t1);
                    t1 = it1.hasNext() ? it1.next() : null;
                }
                else if(t1 == null || (t2 != null && t1.getTimestamp() < t2.getTimestamp())){
                    merged_list.add(t2);
                    t2 = it2.hasNext() ? it2.next() : null;
                }
            }
    
            this.newsFeedCache = merged_list;
        }
    
        /*
        * Removes tweets posted by a followee from the cached news feed.
        */
        public void removeTweetsFromCache(LinkedList<Tweet> followee_tweets){
            if(followee_tweets == null){
                return;
            }
            
            Set<Integer> followee_tweets_id = new HashSet<>();
    
            for(Tweet followee_tweet : followee_tweets){
                followee_tweets_id.add(followee_tweet.getTweetId());
            }
    
            Iterator<Tweet> it = this.newsFeedCache.iterator();
            while(it.hasNext()){
                Tweet tweet = it.next();
                if(followee_tweets_id.contains(tweet.getTweetId())){
                    it.remove();
                }
            }
        }
    }
    
    class UserStore{
        Map<Integer, User> user_mapper;
    
        public UserStore(){
            user_mapper = new HashMap<>();
        }
    
        public User getUserById(int userId){
            user_mapper.putIfAbsent(userId, new User(userId));
            return user_mapper.get(userId);
        }
    }
    
    class Twitter {
        static int curr_timestamp = 0;
        final int NEWS_FEED_LIMIT = 10;
        UserStore user_store;
    
        public Twitter() {
            user_store = new UserStore();
        }
        
        /*
        * Posts a tweet for a given user and adds it to the news feed cache of the user and all their followers.
        */
        public void postTweet(int userId, int tweetId) {
            User user = user_store.getUserById(userId);
            Tweet new_tweet = user.postTweet(tweetId, curr_timestamp++);
    
            user.addTweetIntoCache(new_tweet);
    
            Set<User> followers = user.getFollowers();
            for(User follower : followers){
                follower.addTweetIntoCache(new_tweet);
            }
        }
        
        /**
        * Retrieves the news feed for a given user, consisting of the latest tweets in the user's cache.
        * It limits the number of tweets returned by the constant NEWS_FEED_LIMIT.
        */
        public List<Integer> getNewsFeed(int userId) {
            List<Integer> news_feed = new ArrayList<>();
        
            User user = user_store.getUserById(userId);
            LinkedList<Tweet> newsFeedCache = user.getNewsFeedCache();
    
            for(Tweet tweet : newsFeedCache){
                news_feed.add(tweet.getTweetId());
                if(news_feed.size() == NEWS_FEED_LIMIT){
                    break;
                }
            }
    
            return news_feed;
        }
        
        public void follow(int followerId, int followeeId) {
            User follower = user_store.getUserById(followerId);
            User followee = user_store.getUserById(followeeId);
    
            if(follower.getFollowing().contains(followee)){
                return;
            }
    
            follower.addFollowee(followee);
            followee.addFollower(follower);
    
            follower.mergeTweetsIntoCache(followee.getTweets());
        }
        
        public void unfollow(int followerId, int followeeId) {
            User follower = user_store.getUserById(followerId);
            User followee = user_store.getUserById(followeeId);
    
            if(!follower.getFollowing().contains(followee)){
                return;
            }
    
            follower.removeFollowee(followee);
            followee.removeFollower(follower);
    
            follower.removeTweetsFromCache(followee.getTweets());
        }
    }
    
    /**
     * Your Twitter object will be instantiated and called as such:
     * Twitter obj = new Twitter();
     * obj.postTweet(userId,tweetId);
     * List<Integer> param_2 = obj.getNewsFeed(userId);
     * obj.follow(followerId,followeeId);
     * obj.unfollow(followerId,followeeId);
     */
}

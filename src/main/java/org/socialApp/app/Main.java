package org.socialApp.app;

import org.socialApp.service.*;
import org.socialApp.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {

        AuthService auth = new AuthService();
        profileService ps = new profileService();
        FriendService fs = new FriendService();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("1) Register");
            System.out.println("2) Login");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                System.out.print("Enter username: ");
                String username = sc.nextLine();

                System.out.print("Enter full name: ");
                String fullname = sc.nextLine();

                System.out.print("Enter email: ");
                String email = sc.nextLine();

                System.out.print("Enter password: ");
                String pass = sc.nextLine();

                log.info("Attempting to register user: {}", username);

                boolean success = auth.registerUser(username, fullname, email, pass);
                System.out.println(success ? "Registered!" : "Failed!");

                if (success) log.info("User registered: {}", username);
                else log.warn("User registration failed for {}", username);
            }
            else if (choice == 2) {

                System.out.print("Enter username: ");
                String username = sc.nextLine();

                System.out.print("Enter password: ");
                String pass = sc.nextLine();

                log.info("Login attempt for {}", username);

                Optional<User> userOpt = auth.loginUser(username, pass);

                if (userOpt.isPresent()) {

                    User user = userOpt.get();
                    log.info("User logged in successfully: {}", username);

                    System.out.println("Welcome " + user.getFullName());

                    LoginHistoryService lhs = new LoginHistoryService();
                    lhs.saveLogin(user.getId());
                    log.info("Login history recorded for {}", username);
                    System.out.println("Login recorded!");

                    String userIdStr = String.valueOf(user.getId());

                    if (!ps.profileExists(userIdStr)) {

                        System.out.println("\nCreate Profile:");

                        System.out.print("Bio: ");
                        String bio = sc.nextLine();

                        System.out.print("Location: ");
                        String location = sc.nextLine();

                        System.out.print("DOB (YYYY-MM-DD): ");
                        String dob = sc.nextLine();

                        System.out.print("Profile Picture URL: ");
                        String pic = sc.nextLine();

                        boolean done = ps.registerProfile(userIdStr, bio, location, dob, pic);

                        if (done) {
                            log.info("Profile created for user {}", username);
                            System.out.println("Profile created!");
                        } else {
                            log.error("Failed to create profile for {}", username);
                            System.out.println("Failed to create profile!");
                        }

                    } else {
                        System.out.println("Profile already exists! Skipping profile creation.");
                        log.info("Profile already exists for {}", username);
                    }

                    while (true) {

                        System.out.println("\n=== MENU ===");
                        System.out.println("1) Add Friend");
                        System.out.println("2) View Friends");
                        System.out.println("3) View Profile");
                        System.out.println("4) View Login History");
                        System.out.println("5) Create Post");
                        System.out.println("6) View Feed");
                        System.out.println("7) Like a Post");
                        System.out.println("8) Exit");
                        System.out.print("Choose: ");

                        int f = sc.nextInt();
                        sc.nextLine();

                        if (f == 1) {
                            System.out.print("Enter friend userId: ");
                            long fid = sc.nextLong();
                            sc.nextLine();

                            if (!auth.userExists(fid)) {
                                System.out.println("Invalid user id — no such user.");
                                log.warn("Invalid friend id {} attempted by {}", fid, username);
                            } else if (fid == user.getId()) {
                                System.out.println("You cannot add yourself.");
                                log.warn("{} attempted to add themselves as friend", username);
                            } else {
                                boolean ok = fs.addFriend(user.getId(), fid);
                                System.out.println(ok ? "Friend added!" : "Failed (maybe already added)");
                                log.info("User {} attempted to add friend {}", username, fid);
                            }

                        } else if (f == 2) {
                            System.out.println("Your Friends:");
                            fs.viewFriends(user.getId()).forEach(System.out::println);
                            log.info("{} viewed friend list", username);

                        } else if (f == 3) {
                            System.out.println("\n=== YOUR PROFILE ===");
                            System.out.println(ps.viewProfile(user.getId()));
                            log.info("{} viewed their profile", username);

                        } else if (f == 4) {
                            System.out.println("\n=== YOUR LOGIN HISTORY ===");
                            LoginHistoryService lhsView = new LoginHistoryService();
                            lhsView.viewHistory(user.getId()).forEach(System.out::println);
                            log.info("{} viewed login history", username);

                        } else if (f == 5) {
                            System.out.print("Write your post: ");
                            String text = sc.nextLine();
                            PostService psrv = new PostService();
                            psrv.createPost(user.getId(), text);
                            System.out.println("Post added!");
                            log.info("{} created a post", username);

                        } else if (f == 6) {
                            System.out.println("=== FEED ===");
                            PostService psrv = new PostService();
                            psrv.viewFeed().forEach(System.out::println);
                            log.info("{} viewed feed", username);

                        } else if (f == 7) {
                            System.out.println("=== FEED ===");
                            PostService psrv = new PostService();
                            psrv.viewFeed().forEach(System.out::println);

                            System.out.print("Enter Post ID to like: ");
                            String postId = sc.nextLine();

                            boolean liked = psrv.likePost(postId, user.getId());

                            if (liked) {
                                System.out.println("You liked the post!");
                                log.info("{} liked post {}", username, postId);
                            } else {
                                System.out.println("Already liked or invalid post!");
                                log.warn("User {} failed to like post {}", username, postId);
                            }

                        } else if (f == 8) {
                            System.out.println("Thank you! Exiting...");
                            log.info("{} exited application", username);
                            break;
                        }
                    }

                } else {
                    System.out.println("Login failed!");
                    log.warn("Login failed for {}", username);
                }
            }
        }
    }
}


    import java.sql.*;
import java.util.*;

    public class connector {
        static final String DB_URL = "jdbc:mysql://localhost:3306/community_qa_db";
        static final String USER = "root";   // change if needed
        static final String PASS = "";       // your MySQL password

        static final String ANSI_RESET = "\u001B[0m";
        static final String ANSI_GREEN = "\u001B[32m";
        static final String ANSI_RED = "\u001B[31m";
        static final String ANSI_YELLOW = "\u001B[33m";
        static final String ANSI_BLUE = "\u001B[34m";

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Connection conn = null;
            try {
                conn = DriverManager.getConnection(DB_URL, USER, PASS);
                printAsciiLogo();
                int choice;
                do {
                    printMenu();
                    choice = scanner.nextInt();
                    scanner.nextLine();
                    switch(choice) {
                        case 1 -> createUser(conn, scanner);
                        case 2 -> postQuestion(conn, scanner);
                        case 3 -> writeAnswer(conn, scanner);
                        case 4 -> castVote(conn, scanner);
                        case 5 -> writeComment(conn, scanner);
                        case 6 -> viewQuestions(conn);
                        case 7 -> viewAllComments(conn);
                        case 8 -> viewAllAnswers(conn);
                        case 9 -> viewAnswersToQuestion(conn, scanner);
                        case 10 -> joinSpace(conn, scanner);
                        case 11 -> assignTopicToSpace(conn, scanner);
                        case 12 -> viewAllSpaceTopics(conn);
                        case 13 -> viewAllUsers(conn);
                        case 14 -> System.out.println(ANSI_YELLOW + "Exiting. Goodbye!" + ANSI_RESET);
                        default -> System.out.println(ANSI_RED + "Invalid choice!" + ANSI_RESET);
                    }
                } while (choice != 14);
            } catch (SQLException e) {
                System.out.println(ANSI_RED + "Database error!" + ANSI_RESET);
                e.printStackTrace();
            } finally {
                try { if (conn != null) conn.close(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
        }

        private static void printAsciiLogo() {
            System.out.println(ANSI_BLUE);
            System.out.println("------------------------------------------------");
            System.out.println("        Welcome to AskMeAnything CLI            ");
            System.out.println("------------------------------------------------" + ANSI_RESET);
        }

        private static void printMenu() {
            System.out.println(ANSI_BLUE);
            System.out.println("+-------------------------------------------+");
            System.out.println("|               Q&A Menu                    |");
            System.out.println("+-------------------------------------------+" + ANSI_RESET);
            System.out.println("| 1. Create a User                          |");
            System.out.println("| 2. Post a Question                        |");
            System.out.println("| 3. Write an Answer                        |");
            System.out.println("| 4. Cast a Vote                            |");
            System.out.println("| 5. Write a Comment                        |");
            System.out.println("| 6. View All Questions                     |");
            System.out.println("| 7. View All Comments                      |");
            System.out.println("| 8. View All Answers                       |");
            System.out.println("| 9. View Answers to a Question             |");
            System.out.println("| 10. Join a Space                          |");
            System.out.println("| 11. Assign Topic to a Space               |");
            System.out.println("| 12. View All Space Topics                 |");
            System.out.println("| 13. View All Users                        |");
            System.out.println("| 14. Exit                                  |");
            System.out.println("+-------------------------------------------+");
            System.out.print("Enter your choice: ");
        }

        // ========== CRUD IMPLEMENTATIONS ==========

        private static void createUser(Connection conn, Scanner scanner) throws SQLException {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine();
            System.out.print("Enter last name: ");
            String lastName = scanner.nextLine();
            System.out.print("Enter email: ");
            String email = scanner.nextLine();
            System.out.print("Enter bio: ");
            String bio = scanner.nextLine();
            System.out.print("Enter profile image URL (press Enter to skip): ");
            String profileImageURL = scanner.nextLine();

            String sql = "INSERT INTO users (username, first_name, last_name, email, bio, profile_image_url) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, username);
                pstmt.setString(2, firstName);
                pstmt.setString(3, lastName);
                pstmt.setString(4, email);
                pstmt.setString(5, bio);
                pstmt.setString(6, profileImageURL.isEmpty() ? null : profileImageURL);
                pstmt.executeUpdate();
                System.out.println(ANSI_GREEN + "User created successfully!" + ANSI_RESET);
            }
        }

        private static void postQuestion(Connection conn, Scanner scanner) throws SQLException {
            System.out.print("Enter space ID (or 0 for none): ");
            int spaceId = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter author ID: ");
            int authorId = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter title: ");
            String title = scanner.nextLine();
            System.out.print("Enter details: ");
            String details = scanner.nextLine();

            String sql = "INSERT INTO questions (space_id, author_id, title, details) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                if (spaceId == 0) pstmt.setNull(1, Types.INTEGER); else pstmt.setInt(1, spaceId);
                pstmt.setInt(2, authorId);
                pstmt.setString(3, title);
                pstmt.setString(4, details);
                pstmt.executeUpdate();
                System.out.println(ANSI_GREEN + "Question posted!" + ANSI_RESET);
            }
        }

        private static void writeAnswer(Connection conn, Scanner scanner) throws SQLException {
            System.out.print("Enter Question ID: ");
            int qid = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Author ID: ");
            int aid = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter content: ");
            String content = scanner.nextLine();

            String sql = "INSERT INTO answers (question_id, author_id, content) VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, qid);
                pstmt.setInt(2, aid);
                pstmt.setString(3, content);
                pstmt.executeUpdate();
                System.out.println(ANSI_GREEN + "Answer added!" + ANSI_RESET);
            }
        }

        private static void writeComment(Connection conn, Scanner scanner) throws SQLException {
            System.out.print("Enter Parent ID (Answer/Comment ID): ");
            int parentId = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Parent Type (ANSWER/COMMENT): ");
            String parentType = scanner.nextLine().toUpperCase();
            System.out.print("Enter User ID: ");
            int userId = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter comment: ");
            String content = scanner.nextLine();

            String sql = "INSERT INTO comments (parent_id, parent_type, user_id, content) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, parentId);
                pstmt.setString(2, parentType);
                pstmt.setInt(3, userId);
                pstmt.setString(4, content);
                pstmt.executeUpdate();
                System.out.println(ANSI_GREEN + "Comment posted!" + ANSI_RESET);
            }
        }

        private static void castVote(Connection conn, Scanner scanner) throws SQLException {
            System.out.print("Enter User ID: ");
            int userId = scanner.nextInt();
            System.out.print("Enter Entity ID: ");
            int entityId = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Entity Type (QUESTION/ANSWER/COMMENT): ");
            String entityType = scanner.nextLine().toUpperCase();
            System.out.print("Enter Vote Type (UPVOTE/DOWNVOTE): ");
            String voteType = scanner.nextLine().toUpperCase();

            String sql = "INSERT INTO votes (user_id, entity_id, entity_type, vote_type) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, userId);
                pstmt.setInt(2, entityId);
                pstmt.setString(3, entityType);
                pstmt.setString(4, voteType);
                pstmt.executeUpdate();
                System.out.println(ANSI_GREEN + "Vote recorded!" + ANSI_RESET);
            }
        }

        private static void joinSpace(Connection conn, Scanner scanner) throws SQLException {
            System.out.print("Enter User ID: ");
            int userId = scanner.nextInt();
            System.out.print("Enter Space ID: ");
            int spaceId = scanner.nextInt();

            String sql = "INSERT INTO space_members (user_id, space_id) VALUES (?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, userId);
                pstmt.setInt(2, spaceId);
                pstmt.executeUpdate();
                System.out.println(ANSI_GREEN + "User joined space!" + ANSI_RESET);
            }
        }

        private static void assignTopicToSpace(Connection conn, Scanner scanner) throws SQLException {
            System.out.print("Enter Space ID: ");
            int spaceId = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Topic Name: ");
            String topic = scanner.nextLine();

            String sql = "INSERT INTO space_topics (space_id, topic_name) VALUES (?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, spaceId);
                pstmt.setString(2, topic);
                pstmt.executeUpdate();
                System.out.println(ANSI_GREEN + "Topic assigned!" + ANSI_RESET);
            }
        }

        // ========== VIEWS ==========

        private static void viewQuestions(Connection conn) throws SQLException {
            String sql = "SELECT * FROM questions";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("question_id"));
                    System.out.println("Title: " + rs.getString("title"));
                    System.out.println("Details: " + rs.getString("details"));
                    System.out.println("Author ID: " + rs.getInt("author_id"));
                    System.out.println("-----------------------------------");
                }
            }
        }

        private static void viewAllComments(Connection conn) throws SQLException {
            String sql = "SELECT * FROM comments";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("comment_id"));
                    System.out.println("Content: " + rs.getString("content"));
                    System.out.println("ParentID: " + rs.getInt("parent_id"));
                    System.out.println("UserID: " + rs.getInt("user_id"));
                    System.out.println("-----------------------------------");
                }
            }
        }

        private static void viewAllAnswers(Connection conn) throws SQLException {
            String sql = "SELECT * FROM answers";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("answer_id"));
                    System.out.println("QuestionID: " + rs.getInt("question_id"));
                    System.out.println("Content: " + rs.getString("content"));
                    System.out.println("AuthorID: " + rs.getInt("author_id"));
                    System.out.println("-----------------------------------");
                }
            }
        }

        private static void viewAnswersToQuestion(Connection conn, Scanner scanner) throws SQLException {
            System.out.print("Enter Question ID: ");
            int qid = scanner.nextInt();

            String sql = "SELECT * FROM answers WHERE question_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, qid);
                ResultSet rs = pstmt.executeQuery();
                while (rs.next()) {
                    System.out.println("Answer ID: " + rs.getInt("answer_id"));
                    System.out.println("Content: " + rs.getString("content"));
                    System.out.println("Author ID: " + rs.getInt("author_id"));
                    System.out.println("-----------------------------------");
                }
            }
        }

        private static void viewAllSpaceTopics(Connection conn) throws SQLException {
            String sql = "SELECT * FROM space_topics";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    System.out.println("Space ID: " + rs.getInt("space_id"));
                    System.out.println("Topic: " + rs.getString("topic_name"));
                    System.out.println("-----------------------------------");
                }
            }
        }

        private static void viewAllUsers(Connection conn) throws SQLException {
            String sql = "SELECT user_id, username, first_name, last_name, email, bio, created_at FROM users";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
                System.out.println(ANSI_YELLOW + "\nRegistered Users:\n" + ANSI_RESET);
                while (rs.next()) {
                    System.out.printf("%-6d %-15s %-20s %-30s %-20s\n",
                            rs.getInt("user_id"),
                            rs.getString("username"),
                            rs.getString("first_name") + " " + rs.getString("last_name"),
                            rs.getString("email"),
                            rs.getString("bio"));
                }
                System.out.println();
            }
        }
    }



CREATE DATABASE IF NOT EXISTS community_qa_db;
USE community_qa_db;

CREATE TABLE IF NOT EXISTS users (
  user_id INT NOT NULL AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL,
  first_name VARCHAR(100),
  last_name VARCHAR(100),
  email VARCHAR(255) NOT NULL,
  bio TEXT,
  profile_image_url VARCHAR(1024),
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (user_id),
  UNIQUE KEY ux_users_email (email),
  UNIQUE KEY ux_users_username (username)
);

CREATE TABLE IF NOT EXISTS spaces (
  space_id INT NOT NULL AUTO_INCREMENT,
  creator_id INT NOT NULL,
  name VARCHAR(255) NOT NULL,
  description TEXT,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (space_id),
  CONSTRAINT fk_spaces_creator FOREIGN KEY (creator_id) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS questions (
  question_id INT NOT NULL AUTO_INCREMENT,
  space_id INT,
  author_id INT,
  title VARCHAR(255) NOT NULL,
  details TEXT,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (question_id),
  CONSTRAINT fk_questions_space FOREIGN KEY (space_id) REFERENCES spaces(space_id) ON DELETE SET NULL,
  CONSTRAINT fk_questions_author FOREIGN KEY (author_id) REFERENCES users(user_id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS answers (
  answer_id INT NOT NULL AUTO_INCREMENT,
  question_id INT NOT NULL,
  author_id INT,
  content TEXT NOT NULL,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (answer_id),
  CONSTRAINT fk_answers_question FOREIGN KEY (question_id) REFERENCES questions(question_id) ON DELETE CASCADE,
  CONSTRAINT fk_answers_author FOREIGN KEY (author_id) REFERENCES users(user_id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS comments (
  comment_id INT NOT NULL AUTO_INCREMENT,
  parent_id INT,
  parent_type ENUM('ANSWER','COMMENT') NOT NULL,
  user_id INT,
  content TEXT NOT NULL,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (comment_id),
  CONSTRAINT fk_comments_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS votes (
  vote_id INT NOT NULL AUTO_INCREMENT,
  user_id INT NOT NULL,
  entity_id INT NOT NULL,
  entity_type ENUM('QUESTION','ANSWER','COMMENT') NOT NULL,
  vote_type ENUM('UPVOTE','DOWNVOTE') NOT NULL,
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (vote_id),
  INDEX idx_votes_entity (entity_type, entity_id),
  CONSTRAINT fk_votes_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS space_members (
  space_member_id INT NOT NULL AUTO_INCREMENT,
  user_id INT NOT NULL,
  space_id INT NOT NULL,
  joined_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (space_member_id),
  UNIQUE KEY ux_space_member_user_space (user_id, space_id),
  CONSTRAINT fk_space_members_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
  CONSTRAINT fk_space_members_space FOREIGN KEY (space_id) REFERENCES spaces(space_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS space_topics (
  space_topic_id INT NOT NULL AUTO_INCREMENT,
  space_id INT NOT NULL,
  topic_name VARCHAR(255) NOT NULL,
  assigned_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (space_topic_id),
  UNIQUE KEY ux_space_topic_space_topic (space_id, topic_name),
  CONSTRAINT fk_space_topics_space FOREIGN KEY (space_id) REFERENCES spaces(space_id) ON DELETE CASCADE
);

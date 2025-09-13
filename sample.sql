USE community_qa_db;

-- Users
INSERT INTO users (username, first_name, last_name, email, bio, profile_image_url)
VALUES
('alice123', 'Alice', 'Wong', 'alice@example.com', 'Loves databases and backend dev', 'https://example.com/alice.png'),
('bob99', 'Bob', 'Patel', 'bob@example.com', 'Frontend tinkerer', 'https://example.com/bob.png');

-- Spaces
INSERT INTO spaces (creator_id, name, description)
VALUES
(1, 'TechTalks', 'A space for discussing technology trends and coding tips');

-- Space Members
INSERT INTO space_members (user_id, space_id)
VALUES
(1, 1),
(2, 1);

-- Space Topics
INSERT INTO space_topics (space_id, topic_name)
VALUES
(1, 'Databases'),
(1, 'Web Development');

-- Questions
INSERT INTO questions (space_id, author_id, title, details)
VALUES
(1, 1, 'How to optimize SQL queries?', 'I want to know the best practices for indexing and query optimization in MySQL.');

-- Answers
INSERT INTO answers (question_id, author_id, content)
VALUES
(1, 2, 'You can use EXPLAIN to analyze queries and add proper indexes. Also, avoid SELECT * in production queries.');

-- Comments
INSERT INTO comments (parent_id, parent_type, user_id, content)
VALUES
(1, 'ANSWER', 1, 'That is super helpful, thanks!');

-- Votes
INSERT INTO votes (user_id, entity_id, entity_type, vote_type)
VALUES
(1, 1, 'QUESTION', 'UPVOTE'),
(2, 1, 'ANSWER', 'UPVOTE');

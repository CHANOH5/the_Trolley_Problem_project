CREATE TABLE IF NOT EXISTS question (
  id BIGINT NOT NULL AUTO_INCREMENT,
  title VARCHAR(200) NOT NULL,
  option_a VARCHAR(300) NOT NULL,
  option_b VARCHAR(300) NOT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_question_title (title)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS vote_event (
  id BIGINT NOT NULL AUTO_INCREMENT,
  question_id BIGINT NOT NULL,
  session_id VARCHAR(100) NOT NULL,
  gender VARCHAR(10) NOT NULL,
  age_group VARCHAR(10) NOT NULL,
  choice VARCHAR(2) NOT NULL,
  ip_hash CHAR(64) NOT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_vote_event_question_session (question_id, session_id),
  KEY idx_vote_event_session (session_id),
  CONSTRAINT fk_vote_event_question FOREIGN KEY (question_id) REFERENCES question (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS vote_aggregate (
  id BIGINT NOT NULL AUTO_INCREMENT,
  question_id BIGINT NOT NULL,
  segment_key VARCHAR(50) NOT NULL,
  a_count BIGINT NOT NULL,
  b_count BIGINT NOT NULL,
  total_count BIGINT NOT NULL,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_vote_aggregate_question_segment (question_id, segment_key),
  CONSTRAINT fk_vote_aggregate_question FOREIGN KEY (question_id) REFERENCES question (id)
) ENGINE=InnoDB;

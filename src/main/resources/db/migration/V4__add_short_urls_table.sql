-- Add short urls
CREATE TYPE redirect_type AS ENUM ('temporary', 'permanent');

CREATE TABLE IF NOT EXISTS short_urls (
  short_key   text PRIMARY KEY NOT NULL,
  long_url    text not null,
  redirect_type redirect_type not null default 'temporary',
  created_by  uuid REFERENCES accounts(id),
  expires_at  timestamp(6) with time zone null,
  created_at  timestamp(6) with time zone DEFAULT NOW() NOT NULL,
  updated_at  timestamp(6) with time zone DEFAULT NOW() NOT NULL
);

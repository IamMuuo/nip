ALTER TABLE short_urls
ALTER COLUMN redirect_type TYPE VARCHAR(20)
USING redirect_type::text;

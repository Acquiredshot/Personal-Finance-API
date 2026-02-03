-- V2__Seed_Data.sql
-- Insert demo user (password is 'password123' hashed with BCrypt)
INSERT INTO users (name, email, password, provider, role, enabled)
VALUES ('Demo User', 'demo@example.com', '$2a$10$rZj3KfWWkKW7kFXVGqV.XOr8YwC6WxJVvKYKKj.zSFWZhD5mQXs5W', 'local', 'USER', TRUE);

-- Insert default categories for demo user
INSERT INTO categories (user_id, name, description, color, icon)
VALUES
    (1, 'Food & Dining', 'Restaurants, groceries, and food delivery', '#ef4444', 'utensils'),
    (1, 'Transportation', 'Gas, public transit, parking, and vehicle maintenance', '#3b82f6', 'car'),
    (1, 'Shopping', 'Clothes, electronics, and general shopping', '#8b5cf6', 'shopping-bag'),
    (1, 'Entertainment', 'Movies, games, hobbies, and recreation', '#ec4899', 'film'),
    (1, 'Utilities', 'Electricity, water, internet, and phone bills', '#f59e0b', 'zap'),
    (1, 'Healthcare', 'Medical expenses, pharmacy, and insurance', '#10b981', 'heart'),
    (1, 'Housing', 'Rent, mortgage, and home maintenance', '#6366f1', 'home'),
    (1, 'Education', 'Books, courses, and educational materials', '#06b6d4', 'book');

-- Insert category rules for auto-categorization
INSERT INTO category_rules (category_id, type, pattern, priority)
VALUES
    -- Food & Dining rules
    (1, 'DESCRIPTION_CONTAINS', 'restaurant', 10),
    (1, 'DESCRIPTION_CONTAINS', 'food', 10),
    (1, 'DESCRIPTION_CONTAINS', 'grocery', 10),
    (1, 'DESCRIPTION_CONTAINS', 'coffee', 10),
    (1, 'DESCRIPTION_CONTAINS', 'pizza', 10),
    
    -- Transportation rules
    (2, 'DESCRIPTION_CONTAINS', 'uber', 10),
    (2, 'DESCRIPTION_CONTAINS', 'lyft', 10),
    (2, 'DESCRIPTION_CONTAINS', 'gas', 10),
    (2, 'DESCRIPTION_CONTAINS', 'parking', 10),
    (2, 'DESCRIPTION_CONTAINS', 'metro', 10),
    
    -- Shopping rules
    (3, 'DESCRIPTION_CONTAINS', 'amazon', 10),
    (3, 'DESCRIPTION_CONTAINS', 'shopping', 10),
    (3, 'DESCRIPTION_CONTAINS', 'store', 10),
    
    -- Entertainment rules
    (4, 'DESCRIPTION_CONTAINS', 'netflix', 10),
    (4, 'DESCRIPTION_CONTAINS', 'spotify', 10),
    (4, 'DESCRIPTION_CONTAINS', 'movie', 10),
    (4, 'DESCRIPTION_CONTAINS', 'game', 10),
    
    -- Utilities rules
    (5, 'DESCRIPTION_CONTAINS', 'electric', 10),
    (5, 'DESCRIPTION_CONTAINS', 'water', 10),
    (5, 'DESCRIPTION_CONTAINS', 'internet', 10),
    (5, 'DESCRIPTION_CONTAINS', 'phone', 10);

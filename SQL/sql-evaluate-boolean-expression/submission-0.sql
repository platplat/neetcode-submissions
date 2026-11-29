-- Write your query below
SELECT
    *,
    CASE
        WHEN (operator = '>') AND (
            SELECT value FROM variables WHERE name = left_operand) > (
                SELECT value FROM variables WHERE name = right_operand) THEN true
        WHEN (operator = '=') AND (
            SELECT value FROM variables WHERE name = left_operand) = (
                SELECT value FROM variables WHERE name = right_operand) THEN true
        WHEN (operator = '<') AND (
            SELECT value FROM variables WHERE name = left_operand) < (
                SELECT value FROM variables WHERE name = right_operand) THEN true
        ELSE false
    END AS value
FROM expressions;
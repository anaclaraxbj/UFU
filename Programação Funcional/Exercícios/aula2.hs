maior:: Int -> Int -> Int
maior x y
 | (x>y) = x
 | otherwise = y

calculo :: Char -> Int -> Int -> Int
calculo op x y = case op of
    '+' -> x + y
    '-' -> x - y
    '*' -> x * y
    '%' -> x `div` y
    _   -> 0   -- O underline (_) é o "otherwise" do case of! E devolvemos 0.


retornaSup:: Int -> [Int] -> Int
retornaSup _ [] = 0
retornaSup a (x : xs)
  | x > a = 1 + retornaSup a xs 
  | otherwise = retornaSup a xs

retornaListaSup Int -> [Int] -> [Int]
retornaListaSup _ [] = [0]
ret


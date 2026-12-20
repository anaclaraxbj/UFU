import Data.Char (toUpper)

transf:: [a] -> [a] 
transf [x,y,z]=[x, y, z]
transf [x,y]=[x, y]
transf [x]=[x]
transf []=[]
transf (x:y:xs) = y : x : xs

duplique :: [a] -> [a]
duplique []=[]
duplique (x:xs) = x : x : duplique xs

replique :: [a] -> Int -> [a]
replique [] _ = []
replique (x:xs) y = duplica y x ++ replique xs y
 where
  duplica :: Int -> a -> [a]
  duplica 1 e = [e]
  duplica n e = e : duplica (n-1) e

descarte :: [a] -> Int -> [a] 
descarte [] _ = []
descarte xs y
  | length xs < y = xs
  | otherwise = take (y-1) xs ++ descarte (drop y xs) y

prefixo :: Eq a => [a] -> [a] -> Bool 
prefixo [] _ = True
prefixo _ [] = False 
prefixo (x:xs) (y:ys)
 | x == y = prefixo xs ys
 | otherwise = False

subseq :: Eq a => [a] -> [a] -> Bool
subseq [] _ = True
subseq _ [] = False 
subseq xs (y:ys)
 | prefixo xs (y:ys)= True
 | otherwise = subseq xs ys

concatena :: [a] -> [a] -> [a]
concatena [] ys = ys
concatena (x: xs) ys = x : concatena xs ys


comprime :: Eq a => [a] -> [a]
comprime [] = []
comprime [x] = [x]
comprime (x:y:xs) 
 | x == y = comprime (y:xs) 
 | otherwise = x : comprime (y:xs)

empacota :: Eq a => [a] -> [[a]]
empacota [] = []
empacota [x] = [[x]]
empacota (x:y:xs) 
 | x == y = (x : primeiroPacote) : outrosPacotes 
 | otherwise = [x] : empacota (y:xs)
 where
  (primeiroPacote : outrosPacotes) = empacota (y:xs)

positions :: Eq a => a -> [a] -> [Int]
positions y xs = [posicao | (elemento, posicao) <- zip xs [1..] , elemento == y] 

listaNegativa :: (Num a , Ord a) => [a] -> [a]
listaNegativa xs = [negativos | negativos <- xs, negativos < 0]


lista = [x | x <- [10 .. 30], x `mod` 7 == 3]

combina = [ (x,y) | x <- [1..4], y <- [5..8], x+y > 10] 

fatorial :: Int -> Int
fatorial 0 = 1
fatorial x= x * fatorial (x-1)

listaFatorial :: Int -> [Int]
listaFatorial b = [fatorial x | x <- [1..b]]

união :: Eq t => [t] -> [t] -> [t]
união as bs = as ++ [b | b <- bs, not (elem b as)]

interseção :: Eq t => [t] -> [t] -> [t]
interseção as bs = [a | a <- as, not (elem a bs)] ++ [b | b <- bs, not (elem b as)]

map2 :: Num a=> [a] -> [a]
map2 xs = [x + 3 | x <-xs ] 

filter2 :: (Num a, Ord a) => [a] -> [a]
filter2 xs = [x | x <- xs, x > 7]

concat2 :: [a] -> [a] -> [(a,a)]
concat2 xs ys= [(x,y) | x <- xs, y <- ys]

filter3 :: (Num a, Ord a) => [(a,a)] -> [a]
filter3 xsy = [x + y| (x,y) <- xsy , x+y > 3]  

transposta :: [[Int]] -> [[Int]]
transposta xs = [[linha !! i | linha <- xs ] | i <- [0 .. length (head xs) -1]]

expande :: (a -> Bool) -> [a] -> [[a]]
expande _ [] = []
expande _ [x] = [[x]]
expande p (x:y:xs)
  | p x == p y =  (x : grupoAtual) : outrosGrupos
  | otherwise  = [x] : expande p (y:xs)
   where
   (grupoAtual : outrosGrupos) = expande p (y:xs)

duasVezes f x = f (f x)
dobro x = 2 * x
quadrado x = x * x

quádruplo = duasVezes dobro
-- o quádruplo pega o x e aplica na função do dobro fazendo (2 *x) depois pega o resultado e aplica de novo na função dobro fazendo 2 * (2 * x)

quarta = duasVezes quadrado 
-- a quarta aplica dessa forma a função quadrado em duas vezes (x * x)  * (x  * x)

-- quádruplo é uma função porque ela é definida como uma outra função aplicada a uma função de x, então ela se torna útil mesmo sem argumentos

dig2int :: [Integer] -> Integer
dig2int xs = foldr (\x acc -> x + 10 * acc) 0 xs

sufixos :: [a] -> [[a]]
sufixos xs = foldr (\y  acc-> (y : head acc) : acc) [[]] xs  

maior :: [Int] -> Int
maior (x:xs) = foldl max x xs

contaSe :: (a -> Bool) -> [a] -> Int
contaSe f (i:xs) = foldl (\ys x -> if f x ==True then  ys + 1 else ys +0) 0 xs

prodImpares :: [Int] -> Int
prodImpares xs = foldr (\x acc-> x * acc) 1 (filter odd xs) 

mapComFoldl :: (a -> b) -> [a] -> [b]
mapComFoldl f xs = foldl (\ acc x-> acc ++ [f x]) [] xs

distâncias :: [(Float, Float)] -> [Float]
distâncias xsy = [ sqrt (x^2 + y^2) | (x, y) <- xsy]

seqGeom :: Num a => a -> a -> Int -> [a]
seqGeom a r n = [a * (r ^ k) | k <- [0 .. n-1]]


média :: Fractional a => [a] -> a
média xs = somaEl / fromIntegral tamanho
  where
  (somaEl, tamanho) = (foldl (+) 0 xs , length xs)

supMédia :: (Fractional a, Ord a) => [a] -> [a]
supMédia xs =[x | x <- xs, x > médialista]
   where
   médialista = média xs

separaNomes :: [String] -> ([String], [String])
separaNomes xsy = ( [head (words nome) | nome <- xsy] , [last (words nome) | nome <- xsy] )

maiúsculas :: [String] -> String
maiúsculas xys = foldr (\ palavra acc -> map toUpper palavra ++ " " ++ acc) "" xys

dig23int :: [Int] -> Int
dig23int xs = foldr (\x acc-> x + 10 * acc) 0 xs 

removeDuplicatas1 :: Eq a=> [a] -> [a] 
removeDuplicatas1 xs = foldl (\acc x -> if elem x acc then acc else x : acc) [] xs  

máximos :: [(Int, Int)] -> [Int]
máximos xsy = [if x > y then x else y | (x, y) <- xsy]

abrev :: [String] -> [String]
abrev xys = [head x : ". " ++ last (words x) | x <- xys] 

combinações :: Int -> [a] -> [[a]]
combinações 0 _ = [[]]
combinações _ [] = []
combinações k (x: xs) = [x : ys| ys <- combinações (k-1) xs ] ++ combinações k xs 

reverseComp :: [a] -> [a] -> [a]
reverseComp xs ys = [x| x <- xs]

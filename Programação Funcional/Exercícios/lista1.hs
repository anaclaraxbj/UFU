equacao1 :: Double -> Double -> Double -> Double
equacao1 a x b = (a * x) + b

equacao2 :: Double -> Double -> Double -> Double -> Double
equacao2 a x b c = (a * (x *x)) + ( b* x) + c 

mindois :: Int -> Int -> Int
minTrês :: Int -> Int -> Int -> Int

mindois x y= if(x<= y)
 then x
 else y

minTrês x y z = if (x<=y && x<=z)
 then x
 else if (y<z)
 then y
 else z

médiaTrês :: Int -> Int -> Int -> Int

médiaTrês x y z = (x+y+z)`div`3

quantosAcimaMédia :: Int -> Int -> Int -> Int

quantosAcimaMédia x y z= if(x > médiaTrês x y z)
 then 1
 else 0
 +  if(y > médiaTrês x y z)
 then 1
 else 0
 +  if(z > médiaTrês x y z)
 then 1
 else 0

função1 :: Int -> Int
função1 x= if(x<= 0)
 then 0
 else x

função2 :: Double -> Double
função2 r= if(r<= 1)
 then r
 else 1/(r*r)

altura:: Double -> Double -> Double
altura v t = (v * t) - ((9.8 * t * t) / 2)

velocidadeAtual :: Double -> Double -> Double
velocidadeAtual v t = v - (9.8 *t)

-- Defina uma função que recebe trˆes n´umeros inteiros representando, respectivamente, um dia, um mês e um ano e verifica se os n´umeros formam uma data v´alida. A sua fun¸c˜ao deve devolver True ou False.
validata:: Int -> Int -> Int -> Bool
validata d m a 
 | (d>0 && d<=31) && (m>0 && m<=12) && (a>0 && a<=2026) = True
 | otherwise = False

char2Num :: Char -> Int
char2Num c= case c of
 '0' -> 0
 '1' -> 1
 '2' -> 2
 '3' -> 3
 '4' -> 4
 '5' -> 5
 '6' -> 6
 '7' -> 7
 '8' -> 8
 '9' -> 9
 _ -> 0

-- Escreva uma fun¸c˜ao entre :: Integer -> Integer -> Integer -> Bool tal que entre m n p s´o devolve True se n est´a entre m e p. Use essa fun¸c˜ao para definir a fun¸c˜ao
entre:: Int -> Int -> Int -> Bool
entre m n p
 | (m<n && p>n) = True 
 | otherwise = False

-- Dˆe uma defini¸c˜ao para a fun¸c˜aoquantasIguais :: Integer -> Integer -> Integer -> Integer 4 que devolve quantos de seus argumentos s˜ao iguais
quantasIguais :: Int -> Int -> Int ->Int
quantasIguais i1 i2 i3 
 | (i1==i2) && (i2==i3) && (i3==i1) = 3
 | (i2 == i3)||(i3==i1) || (i1==i2) = 2
 | otherwise = 0
 

horas :: Int -> Int -> Int -> Int
horas h m s = (h*3600) + (m*60) + s

bissexto :: Int -> Bool
bissexto a 
 | a `mod` 400 == 0 = True
 | a `mod` 100 == 0 = False
 | a `mod` 4 == 0 = True
 | otherwise = False

minD :: Int -> Int -> Int
minD a b
 | a < b = a
 | b < a = b

minT :: Int -> Int -> Int -> Int
minT a b c
 | (a < b) && (a < c) = a
 | (b < a) && (b < c) = b
 | otherwise = c

médiaT :: Int -> Int -> Int -> Int

médiaT x y z = div (x+y+z) 3

maxTrêsOcorrências :: Int -> Int -> Int -> (Int, Int)
maxTrêsOcorrências a b c = (maior, ocorrências)
  where
   maior = if(a>b) && (a>c) then a
   else if (b>c) then b
   else c

   ocorrências = (if a == maior then 1 else 0) +
              (if b == maior then 1 else 0) +               
              (if c == maior then 1 else 0) 

ordenaTripla :: (Int,Int,Int) -> (Int,Int,Int)
ordenaTripla (a,b,c) = (menor, meio, maior)
 where 
   maior = if(a>b) && (a>c) then a
   else if (b>c) then b
   else c 

   menor = if(a<b) && (a<c) then a
   else if (b<c) then b
   else c

   meio 
          | a == maior && b== menor = c 
          | a == maior && c== menor = b
          | b == maior && c== menor = a
          | b == maior && a== menor = c
          | c == maior && b== menor = a
          | c == maior && a== menor = b

eq1 :: Int -> Int -> Int -> Int
eq1 a x b = (a*x) + b

eq2 :: Int -> Int -> Int -> Int -> Int
eq2 a x b c = (a*(x*x)) + (b*x) + c

numRaiz :: Double -> Double -> Double -> Int
numRaiz a b c 
  | delta > 0 = 2
  | delta < 0 = 0
  | otherwise = 1

 where
  delta= (b*b) - (4*a*c)

menorRaiz :: Double -> Double -> Double -> Double
menorRaiz a b c 
  | delta <0 = 0
  | raiz1< raiz2 = raiz1
  | otherwise = raiz2
 where 
  delta = (b*b) - (4*a*c)
  raiz1 =  (sqrt(delta) + b) /(2*a)
  raiz2 =  (sqrt(delta) - b) /(2*a)
 
funçãoMat1 :: Int -> Int 
funçãoMat1 x
  | x<= 0 = 0
  | otherwise = x
  

funçãoMat2 :: Double -> Double 
funçãoMat2 r
  | r<= 1 = r
  | otherwise =  1 / (r*r)

fib :: Int -> Int
fib 0 = 0
fib 1 = 1
fib n = fib (n - 1) + fib (n - 2)

mdc :: Int -> Int -> Int
mdc a 0 = a
mdc a b = mdc b (a `mod` b)


maiúsculas :: String -> String
maiúsculas [] = []
maiúsculas (letra:resto)
 | letra >= 'a' && letra <= 'z' = converteletra letra: maiúsculas resto
 | otherwise = letra : maiúsculas resto

converteletra :: Char -> Char
converteletra x = toEnum (fromEnum x-32)

contaPar :: [Int] -> (Int, Int)
contaPar [] = (0, 0)
contaPar (x:xs)
  | x `mod` 2 == 0 = (par+1, impar)
  | otherwise = (par, impar +1)
  where
   (par, impar) = contaPar xs



conta :: [Int] -> Int
conta [] = 0
conta (_:xs) = 1 + conta xs

somaEl :: [Int] -> Int
somaEl []= 0
somaEl (x:xs)= x + somaEl xs



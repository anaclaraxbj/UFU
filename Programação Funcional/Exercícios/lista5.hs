import Data.Char (isSpace)

segmentos :: (a-> Bool) -> [a] -> [[a]]
segmentos p [] = []
segmentos p (x:xs) 
   | p x = bloco : segmentos p ys
   | otherwise = segmentos p xs
   where
   bloco = x : takeWhile p xs
   ys = dropWhile (not . p) (dropWhile p xs)
  
linhas :: String -> [String]
linhas xs = segmentos (/= '\n') xs

palavras :: String -> [String]
palavras xs = segmentos (not . isSpace) xs

foldn :: (a -> a) -> a -> Int -> a 
foldn f e 0 = e
foldn f e n = f (foldn f e (n-1))

replica :: Int -> a -> [a]
replica n v = foldn (v:) [] n

dupS :: String -> String
dupS [] = []
dupS (x:xs) = replica 2 x ++ dupS xs

pertence :: Eq a => a -> [a] -> Bool 
pertence v xs = foldr (\x acc -> x == v || acc) False xs 

type Cidade = String

data ClasseTrem = Primeira | Segunda deriving (Show)
data ClasseAviao = Executiva | Economica deriving (Show)

data Bilhete = Trem Cidade Cidade ClasseTrem
    | Onibus Cidade Cidade
    | Aviao Cidade Cidade ClasseAviao
    deriving (Show)

type Viagem = [Bilhete]

origem :: Bilhete -> Cidade
origem (Trem o _ _) = o
origem (Onibus o _) = o
origem (Aviao o _ _) = o
      
destino :: Bilhete -> Cidade
destino (Trem _ o _) = o
destino (Onibus _ o) = o
destino (Aviao _ o _) = o

passagem :: Viagem -> Bool
passagem [] = True
passagem [_]= True
passagem (b1:b2:xs)
   | destino b1 == origem b2 = passagem (b2:xs)
   | otherwise = False

type Nome = String
type Telefone = String
type Texto = String
type Data = (Int, Int, Int)

data Horario = AM Int Int | PM Int Int deriving (Show, Eq)
data RedeSocial = WhatsApp | LinkedIn | Facebook deriving (Show)

data Remetente = Contato Nome | Fone Telefone deriving (Show, Eq)
type Mensagem = (Remetente, Texto, Data, Horario, RedeSocial)

type CaixaEntrada = [Mensagem]

mensagensAna :: CaixaEntrada
mensagensAna = [(Contato "Ana Paula Silva", "Banco de Talentos da USP", (15,08,2015), PM 6 57, LinkedIn), (Fone "3232-3232", "Reuniao 14h Licoes", (11,08,2015), AM 8 50, WhatsApp)]

hora :: Horario -> (Int, Int)
hora (AM h m)
     | h == 12 = (0, m)
     | otherwise = (h, m)
hora (PM h m)
     | h == 12 = (12, m)
     | otherwise = (h+12, m)

chavedoTempo :: Mensagem -> (Int, Int, Int, (Int, Int))
chavedoTempo (_, _, (d,m,a), h, _) = (a, m, d, hora h)

ordeneMSM :: CaixaEntrada -> CaixaEntrada
ordeneMSM [] = []
ordeneMSM (pivo:xs) = maisRecentes ++ [pivo] ++ maisAntigas
  where
      maisRecentes = ordeneMSM [m | m <- xs, chavedoTempo m >= chavedoTempo pivo]
      maisAntigas  = ordeneMSM [m | m <- xs, chavedoTempo m <  chavedoTempo pivo]

msmAnaordem = ordeneMSM mensagensAna

consultaMSM :: Remetente -> CaixaEntrada -> [Mensagem]
consultaMSM alvo mensagens = take 2 mensagensCont
  where
   mensagensCont = [m | m@(rem, _, _,_ , _) <- mensagens, rem == alvo]

type Rodada = [Jogo]
type Jogo = ((Time,Gols),(Time,Gols))
type Time = String
type Gols = Int

qualTime :: Jogo -> Bool
qualTime ((t1, _), (t2, _))
  | t1==t2 = False
  | otherwise = True

diferentes :: Rodada -> Bool
diferentes [] = True
diferentes (x:xs) = qualTime x && diferentes xs

timesDif :: [Time] -> Bool
timesDif [] = True
timesDif (x:xs)
 | elem x xs = False
 | otherwise = True

extraiTimes :: Rodada -> [Time]
extraiTimes [] = []
extraiTimes (((t1, _), (t2, _)) : resto ) = t1 : t2 : extraiTimes resto


semrepet :: Rodada -> Bool 
semrepet xs = timesDif (extraiTimes xs)

empates :: Rodada -> [(Time,Time)]
empates [] = []
empates (((t1, p1), (t2, p2)) : resto)
  | p1 == p2 = (t1, t2) : empates resto
  | otherwise = empates resto

contaPonto :: Jogo -> (Time, Int)
contaPonto ((t1, p1), (t2, p2)) = (t1, p1)

pontos :: Rodada -> [(Time, Int)]
pontos []= []
pontos (((t1, p1), (t2, p2)) : resto)
  | p1 == p2 = (t1, 1) : (t2, 1) : pontos resto
  | p1 > p2 = (t1,3) : (t2, 0) : pontos resto
  | otherwise = (t1, 0) : (t2, 3) : pontos resto
 
data ArvBin a = Vazia | No (ArvBin a) a (ArvBin a) deriving (Show)

mapA :: (a -> b) -> ArvBin a -> ArvBin b
mapA _ Vazia = Vazia
mapA f (No esq v dir) = No (mapA f esq) (f v) (mapA f dir)

arvoreTeste :: ArvBin Int
arvoreTeste = No (No (No Vazia 8 Vazia) 6 (No Vazia 7 Vazia)) 1 (No (No Vazia 9 Vazia) 4 Vazia)

filterA :: (a-> Bool) -> ArvBin a -> ArvBin a 
filterA _ Vazia= Vazia
filterA p (No esq v dir)
  |p v = No (filterA p esq) v (filterA p dir)
  | otherwise = Vazia

data Mobile = Pendente Int | Barra Mobile Mobile

peso :: Mobile -> Int
peso (Pendente p) = p
peso (Barra esq dir) = peso esq + peso dir

data DadosPessoa= Pessoa {
  nome1 :: String,
  idade :: Int 
} deriving (Show)

validarIdade :: DadosPessoa -> Either String DadosPessoa
validarIdade p
  | idade p > 120 || idade p < 0 =  Left "Idade invalida"
  | otherwise =  Right p

pessoaCerta = Pessoa "Ana" 25
pessoaErrada = Pessoa "Vampiro" 200

data DadosEstudante = Estudante  {
  matrícula :: Int, 
  nome :: String,
  notas :: [Double]
}

médiaAprovação :: DadosEstudante -> Maybe Double 
médiaAprovação p 
  |null (notas p) = Nothing
  |otherwise = Just (soma / fromIntegral (length (notas p)))
   where
    soma = foldr (+) 0 (notas p) 


  

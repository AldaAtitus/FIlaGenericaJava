    Respostas das Perguntas Teóricas

        1) Qual a vantagem de utilizar uma única classe genérica Fila<T> em vez de criar classes específicas como FilaCliente, FilaChamado, FilaPedido?
Vantagens da classe genérica Fila<T>:

Reutilização de código:	Uma única implementação serve para qualquer tipo, evitando duplicar o mesmo código várias vezes.

Manutenção simplificada: Se precisar corrigir um bug ou adicionar uma funcionalidade, altera-se apenas a classe Fila<T>, não 3 ou mais classes separadas.

DRY (Don't Repeat Yourself): Segue o princípio de não repetir código desnecessariamente.
        
Flexibilidade: Pode ser usada para qualquer tipo futuro (ex: Fila<Produto>, Fila<Fornecedor>) sem modificar a classe original.
        
Redução de erros: Menos código duplicado significa menos lugares onde erros podem ocorrer.

        
        2) Como os tipos genéricos contribuem para o conceito de Type Safety?
Type Safety (Segurança de Tipos) significa que o compilador Java verifica se os tipos estão sendo usados corretamente, evitando erro em tempo de execução.

Como os genéricos garantem Type Safety:
        
Verificação em tempo de compilação: O compilador impede que você adicione um tipo errado à fila.
        
Eliminação de casts desnecessários: Não precisa ficar convertendo objetos com (Cliente) ao retirar da fila.

Prevenção de ClassCastException: O erro aparece na compilação, não durante a execução do programa.


        3) O que aconteceria se a implementação utilizasse ArrayList<Object> em vez de ArrayList<T>?
Problemas ao usar ArrayList<Object>:

Perda da segurança de tipos: Qualquer objeto pode ser adicionado, misturando tipos diferentes na mesma fila

Casts obrigatórios: Ao retirar um elemento, é necessário fazer cast explícito para o tipo desejado

Erros em tempo de execução: Se um tipo errado for adicionado, o erro só aparecerá quando o cast falhar (ClassCastException)

Código mais verboso e propenso a erros: O programador precisa lembrar qual tipo está em cada posição da fila
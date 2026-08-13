
    public class personagem {

        public String nome;
        public int vida;
        public int niveldepoder;
        public int defesa;

        @Override
        public String toString() {
            return "Personagem{" +
                    "nome='" + nome + '\'' +
                    ", vida=" + vida +
                    ", niveldepoder=" + niveldepoder +
                    ", defesa=" + defesa +
                    '}';
        }

        public String atacar() {
            return "Sub zero atack";
        }

        public int defesa() {
            return vida - 3;
        }
    }



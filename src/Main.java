void main (){
    personagem p1 = new personagem();

    p1.nome = "Sub Zero";
    p1.niveldepoder = 200;
    p1.defesa = 400;
    p1.vida = 1200;

    IO.println("------------- Apresentação do Player 1  -----------------");

    IO.println( "Personagem selecionado: " + p1.nome);
    IO.println("Seu dano: " + p1.niveldepoder);
    IO.println("pontos de defesa: " + p1.defesa);
    IO.println( "pontos de vida: " + p1.vida);

    IO.println("-------------- Defesa/Atack --------------------");

    IO.println(p1.atacar());
    IO.println( "Você recebeu -3 pontos de vida, sua vida esta em: " + p1.defesa());}








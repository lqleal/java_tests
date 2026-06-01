package aulatestes;

public class Usuario {

    private String nome;
    public Usuario(String nome) {
        this.nome = nome;
    }

    public boolean nomeValido() {
        return nome != null && !nome.isEmpty();
    }
}

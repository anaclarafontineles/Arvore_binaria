public class Comunidade implements Comparable<Comunidade> {
    private final String nome;
    private final int numeroSeguidores;
    private final String assuntoPrincipal;

    public Comunidade(String nome, int numeroSeguidores, String assuntoPrincipal) {
        this.nome = nome;
        this.numeroSeguidores = numeroSeguidores;
        this.assuntoPrincipal = assuntoPrincipal;
    }

    @Override
    public int compareTo(Comunidade outra) {
        return Integer.compare(outra.numeroSeguidores, this.numeroSeguidores);
    }

    public String getNome() {
        return nome;
    }

    public int getNumeroSeguidores() {
        return numeroSeguidores;
    }

    public String getAssuntoPrincipal() {
        return assuntoPrincipal;
    }

    @Override
    public String toString() {
        return nome + " (" + numeroSeguidores + " seguidores) - " + assuntoPrincipal;
    }
}
public class AlunoSessao {
    private static Aluno usuarioLogado = null;

    public static void setUsuarioLogado(Aluno aluno) {
        usuarioLogado = aluno;
    }

    public static Aluno getUsuarioLogado() {
        return usuarioLogado;
    }

    public static void limpar() {
        usuarioLogado = null;
    }
}

public class ProfessorSessao {
    private static Professor usuarioLogado = null;

    public static void setUsuarioLogado(Professor professor) {
        usuarioLogado = professor;
    }

    public static Professor getUsuarioLogado() {
        return usuarioLogado;
    }

    public static void limpar() {
        usuarioLogado = null;
    }
}

package model;

public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private int ano;
    private String editora;

    public Livro() {
    }

    public Livro(int id, String titulo, String autor, int ano, String editora) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.editora = editora;
    }

    // getters e setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public String getEditora() { return editora; }
    public void setEditora(String editora) { this.editora = editora; }
}
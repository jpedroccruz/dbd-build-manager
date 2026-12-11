package util;

public class TxtFileUtil {
  private TxtFileUtil() {
  }

  // Os arquivos TXT sao um registro por linha, separados por '|'.
  // Quebras de linha ou pipes dentro do texto (ex: descricao colada da wiki
  // em um JTextArea) quebrariam o registro. Achata as quebras para espaco
  // e troca '|' por '/'.
  public static String escape(String text) {
    if (text == null)
      return "";

    return text.replaceAll("[\\r\\n]+", " ").replace("|", "/").trim();
  }
}

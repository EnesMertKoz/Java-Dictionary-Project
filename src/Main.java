
import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args){

        Dictionary myDictionary = new Dictionary();


        System.out.println("--- Sistem Başlatılıyor --- ");
        myDictionary.loadFromFile();

        myDictionary.listAllWords();

    }
}

class Word{
    private String name, meaning, wordType;
    public Word(String name, String meaning, String wordType){
        this.name = name.toLowerCase().trim();
        this.meaning = meaning.trim();
        this.wordType = wordType;
    }
    public void setName(String name){this.name = name;}
    public void setMeaning(String meaning){this.meaning = meaning;}
    public void setWordType(String wordType){this.wordType = wordType;}

    public String getName(){return name;}
    public String getMeaning(){return meaning;}
    public String getWordType(){return wordType;}

    public String toString() {
        return "[" + wordType + "] " + name + " : " + meaning;
    }
}
class Dictionary{
    private Word[] words ;
    private int size; //güncel kelime sayısı
    private int capacity;//dizinin kapasitesi

    public Dictionary(){
        this.capacity = 2;
        this.words = new Word[capacity];
        this.size = 0;
    }
    private void resize(){
        capacity*=2;
        Word[] newWords = new Word[capacity];
        for(int i = 0;i<words.length;i++){
            newWords[i]= words[i];
        }
        words = newWords;
        System.out.println("(Sistem Bilgisi: Sözlük kapasitesi " + capacity + " boyutuna çıkarıldı.)");
    }
    public void addWord(Word newWord){
        if(size == capacity){
            resize();
        }
        words[size] = newWord;
        size++;
        System.out.println("=> '" + newWord.getName() + "' sözlüğe başarıyla eklendi.");
    }
    public Word searchWord(String searchName){
        for(int i = 0; i< size;i++){
            if(words[i].getName().equalsIgnoreCase(searchName)){return words[i];}
        }
        return null;
    }
    public void listAllWords() {
        if (size == 0) {
            System.out.println("Sözlük henüz boş.");
            return;
        }
        System.out.println("\n--- SÖZLÜKTEKİ TÜM KELİMELER (" + size + ") ---");
        for (int i = 0; i < size; i++) {
            System.out.println(words[i]);
        }
    }
    public void saveToFile(){
        try {
            FileWriter writer = new FileWriter("Sozlük.txt");
            for (int i = 0; i < size; i++) {
                writer.write(words[i].getName() + "," + words[i].getMeaning()
                              + "," + words[i].getWordType() + "\n");
                writer.close();
            }
        }catch (IOException e) {
            System.out.println("Dosya hatası: " + e.getMessage());
        }
    }
    public void loadFromFile(){
        try {
            BufferedReader reader = new BufferedReader(new FileReader("Sözlük.txt"));
            String line;
            while((line = reader.readLine()) != null){
                String[] parts = line.split(",");
                Word loadedWord = new Word(parts[0], parts[1], parts[2]);
                addWord(loadedWord);

            }
            reader.close();
            System.out.println("=> Tüm kelimeler dosyadan başarıyla yüklendi!");


        }catch (IOException e){
            System.out.println("Dosya hatası: " + e.getMessage());
        }
    }
}
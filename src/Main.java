public class Main{
    public static void main(String[] args){

        Dictionary myDictionary = new Dictionary();

        myDictionary.addWord(new Word("computer", "bilgisayar", "Noun"));
        myDictionary.addWord(new Word("code", "kod yazmak", "Verb"));
        myDictionary.addWord(new Word("smart", "akıllı", "Adjective"));
        myDictionary.listAllWords();

        System.out.println("\n--- ARAMA TESTİ ---");
        String sorgu = "computer";
        Word bulunan = myDictionary.searchWord(sorgu);

        if(bulunan != null){
            System.out.println("Kelime bulundu: " + bulunan);
        } else {
            System.out.println("'"+ sorgu +"' kelimesi sözlükte yok.");
        }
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
        for(int i = 0;i<words.length-1;i++){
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
}
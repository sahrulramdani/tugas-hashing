package org.yourcompany.yourproject;

public class App {

    static class HashNode {
        Integer key;
        String value;
        HashNode next;

        HashNode(Integer key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    public static class HashTable {
        private final HashNode[] table;
        private final int capacity;

        public HashTable() {
            this.capacity = 10;
            this.table = new HashNode[capacity];
        }

        private int hash(Integer key) {
            return Math.abs(key) % capacity;
        }

        public void insert(Integer key, String value) {
            int index = hash(key);
            HashNode newNode = new HashNode(key, value);

            if (table[index] == null) {
                table[index] = newNode;
                return;
            }

            HashNode current = table[index];
            while (current.next != null && !current.key.equals(key)) {
                current = current.next;
            }

            if (current.key.equals(key)) {
                current.value = value;
            } else {
                current.next = newNode;
            }
        }

        public String search(Integer key) {
            HashNode current = table[hash(key)];
            while (current != null) {
                if (current.key.equals(key)) return current.value;
                current = current.next;
            }
            return "tidak ditemukan";
        }

        public void remove(Integer key) {
            int index = hash(key);
            HashNode current = table[index];
            HashNode prev = null;

            while (current != null) {
                if (current.key.equals(key)) {
                    if (prev == null) table[index] = current.next;
                    else prev.next = current.next;
                    System.out.println("-> kunci " + key + " berhasil dihapus.");
                    return;
                }
                prev = current;
                current = current.next;
            }
            System.out.println("-> gagal hapus: kunci " + key + " tidak ditemukan.");
        }

        public void display() {
            System.out.println("==== isi hash table ====");
            for (int i = 0; i < capacity; i++) {
                System.out.print("indeks " + i + ": ");
                HashNode current = table[i];
                if (current == null) {
                    System.out.println("null");
                } else {
                    while (current != null) {
                        System.out.print("[" + current.key + ", " + current.value + "] -> ");
                        current = current.next;
                    }
                    System.out.println("null");
                }
            }
            System.out.println("========================\n");
        }

        public static void main(String[] args) {
            HashTable ht = new HashTable();

            System.out.println("---- menguji operasi insert ----");
            ht.insert(15, "data a");
            ht.insert(25, "data b");
            ht.insert(35, "data c");
            ht.insert(11, "data d");
            ht.insert(42, "data e");
            ht.insert(2,  "data f");
            ht.display();

            System.out.println("---- menguji operasi search ----");
            System.out.println("cari kunci 25: " + ht.search(25));
            System.out.println("cari kunci 42: " + ht.search(42));
            System.out.println("cari kunci 99: " + ht.search(99));
            System.out.println();

            System.out.println("---- menguji operasi remove ----");
            ht.remove(25);
            ht.remove(42);
            ht.remove(100);
            System.out.println();

            System.out.println("---- hash table setelah remove ----");
            ht.display();
        }
    }
}

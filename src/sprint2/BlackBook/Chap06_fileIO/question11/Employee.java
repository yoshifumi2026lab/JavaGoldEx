package sprint2.BlackBook.Chap06_fileIO.question11;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 * 
 * 通常のシリアライズはJavaに保存処理を任せる。カスタムシリアライズは保存方法を自分で決められる。
 * 
 * writeObject() と readObject() を使えば、暗号化・圧縮・データ形式の変更など、独自の処理を組み込めるということだよ。
 */

public class Employee implements Serializable {
    private String name;
    private String telephone;

    public Employee(String name, String telephone) {
        super();
        this.name = name;
        this.telephone = telephone;
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        System.out.println("write");
        out.writeObject(name);
        out.writeObject(telephone);
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        System.out.println("read");
        this.name = (String) in.readObject();
        this.telephone = (String) in.readObject();
    }

    public String getName() {
        return name;
    }

    public String getTelephone() {
        return telephone;
    }

    @Override
    public String toString() {
        return "Employee [name=" + name + ",telephone=" + telephone + "]";
    }

}

## Java getter/setterの書き方｜カプセル化とprivate

getter/setterとは、privateにしたフィールドの値を、外から読み取る（getter）・書き換える（setter）ためのpublicメソッド

フィールドを private で隠し、決まったメソッドだけを入り口にする考え方をカプセル化と呼ぶ。

[参考にした記事](https://www.r-jc.jp/news-blog/2669/java-getter-setter%E3%81%AE%E6%9B%B8%E3%81%8D%E6%96%B9%E3%82%AB%E3%83%97%E3%82%BB%E3%83%AB%E5%8C%96%E3%81%A8private/)

まずはコンパイルエラーを再現する（privateに直接アクセスする）

エラーなくすにはpublic に変えることですが、意図しない値も代入可能

```java
package error;

public class Member {
  String name;
  int age;
}

package error;

public class Direct {
    public static void main(String[] args) {
    Member m = new Member();
    m.name = "佐藤";
    m.age = -30;
    System.out.println(m.name + " " + m.age);
  }
}
```

フィールドがpublicだと、どのクラスのどの行からでも自由に書き換えられるため、「値がおかしい」と気づいたときに原因の行を探す範囲が広くなります。

public class SpeedKing {

	static { 
		System.out.println("static 初期化⼦「速さなら誰にも負けない」"); 
	}
	//エントリーNo.2:インスタンス初期化⼦ 
	{ 
		System.out.println("インスタンス初期化⼦「呼び出したときすでに初期化は完了しているっ！」"); 
	}

	//エントリーNo.3:コンストラクター 
	SpeedKing() { 
		          System.out.println("コンストラクター「俺のスピードについてこれるかな？」"); 
	}

}

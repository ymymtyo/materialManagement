package com.example.zairyoumager.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.zairyoumager.entity.UserEntity;
import com.example.zairyoumager.form.UserLoginForm;
import com.example.zairyoumager.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LoginController {
	
	private final UserService userService;
	
	/**
	 * スタッフログイン画面表示（Topページ）
	 * ModelAndViewに新しいuserLoginFormオブジェクトを追加して、ログイン画面を表示する。
	 * @param mv
	 * @return ModelAndView
	 */
	@GetMapping("/")
	public ModelAndView login(ModelAndView mv) {
		// 新規スタッフインスタンス（画面バインド用）をModelAndViewに追加
		mv.addObject("userLoginForm", new UserLoginForm());
		// ログイン画面表示
		mv.setViewName("userLogin");
		return mv;
	}

	/**
	 * スタッフ認証
	 * ログイン画面（userLogin.html)で【ログイン】ボタンを押下後、処理を開始する。
	 * 
	 * ユーザー認証を行い、認証が成功した場合はインストラクター一覧を表示する。
	 * バリデーションエラーがある場合や認証が失敗した場合は、ログイン画面にエラーメッセージを表示する。
	
	 * @param userLoginForm
	 * @param result
	 * @param mv
	 * @param session HttpSessionオブジェクト
	 * @param request
	 * @param redirectAttributes
	 * @return ModelAndView
	 */ 
	@PostMapping("/login")
	public ModelAndView login(@ModelAttribute @Validated UserLoginForm userLoginForm,
			BindingResult result,
			ModelAndView mv,
			HttpSession session,
			HttpServletRequest request,
			RedirectAttributes redirectAttributes) {

		if (!result.hasErrors()) {
			// バリデーションエラーなし
			// UserLoginForm→UserEntityに変換
			UserEntity userEntity = convertToUserEntity(userLoginForm);

			// DBからuser検索
			UserEntity user = userService.selectUser(userEntity);

			if (user != null) {
				// スタッフが見つかった場合
				// 現在のセッションを無効化
				session.invalidate();

				// 新しいセッションを開始
				HttpSession newSession = request.getSession(true);
				// セッションにスタッフを格納
				newSession.setAttribute("user", user);

				// top画面表示するためのコントローラーに遷移
				mv.setViewName("redirect:/index");
				return mv;			

			} else {
				// スタッフが見つからない場合
				// エラーメッセージをModelAndViewに追加
				mv.addObject("loginError", "IDまたはパスワードが間違っています");

				// スタッフ（画面バインド用）をModelAndViewに追加
				mv.addObject("userLoginForm", userLoginForm);

				// ログイン画面を表示
				mv.setViewName("userLogin");
				return mv;
			}

		} else {
			// バリデーションエラーあり
			// スタッフ入力情報をModelAndViewに追加してログイン画面へ
			mv.addObject("userLoginForm", userLoginForm);
			mv.setViewName("userLogin");
			return mv;
		}
	}

	/**
	* ログアウト処理
	* 各画面のログアウトボタンを押下後、処理を開始する。
	* 
	* スタッフをログアウトさせ、ログイン画面にリダイレクトする。
	* セッションを無効化して、スタッフのログイン状態をクリアする。
	*
	* @param session HttpSessionオブジェクト
	* @param redirectAttributes リダイレクトアトリビュート
	* @param mv ModelAndViewオブジェクト
	* @return ModelAndView ログイン画面へのリダイレクト
	*/
	@GetMapping("/logout")
	public ModelAndView logout(HttpSession session, RedirectAttributes redirectAttributes, ModelAndView mv) {
		// セッションを無効化
		if (session != null) {
			session.invalidate();
		}

		// フラッシュ属性にメッセージを設定
		redirectAttributes.addFlashAttribute("loginError", "ログアウトしました");

		// ログイン画面にリダイレクト
		mv.setViewName("redirect:/");
		return mv;
	}

    /**
     * UserLoginFormからUserEntityに変換する
     * バリデーション後のデータをEntityにマッピングする際に使用する
     * 
     * @return 変換後のUserEntityオブジェクト
     */
    private UserEntity convertToUserEntity(UserLoginForm userLoginForm) {
    		UserEntity userEntity = new UserEntity();
    		userEntity.setUserName(userLoginForm.getUserName());
    		userEntity.setPassword(userLoginForm.getPassword()); 
        return userEntity;
    }

}




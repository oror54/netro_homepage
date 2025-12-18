$(document).ready(function() {
	var $header = $('.header');
	var $mobileMenu = $('#mobile-menu');
	var $mobileBtn = $('.mobile-btn');
	var $body = $('body');
	
	// ============================================
	// 스크롤 감지 및 active 클래스 추가
	// ============================================
	function handleScroll() {
		// 모바일 메뉴가 열려있으면 스크롤 이벤트 무시
		if ($mobileMenu.hasClass('open')) {
			return;
		}
		if ($(window).scrollTop() > 30) {
			$header.addClass('active fixed');
		} else {
			$header.removeClass('active fixed');
		}
	}
	
	$(window).on('scroll', handleScroll);
	handleScroll(); // 초기 실행
	
	// ============================================
	// 헤더 hover 시 active 클래스 추가 (웹)
	// ============================================
	$header.on('mouseenter', function() {
		$header.addClass('active');
	});
	
	$header.on('mouseleave', function() {
		// 스크롤 위치에 따라 active 유지 또는 제거
		if ($(window).scrollTop() <= 30) {
			$header.removeClass('active');
		}
	});
	
	// ============================================
	// 웹 메뉴 hover 처리 (서브메뉴 표시)
	// ============================================
	$('.dpt1.has-submenu').on('mouseenter', function() {
		$(this).addClass('on');
		$header.addClass('active');
	});
	
	$('.dpt1.has-submenu').on('mouseleave', function() {
		$(this).removeClass('on');
		// 헤더 전체에서 마우스가 나갔는지 확인
		setTimeout(function() {
			if (!$header.is(':hover')) {
				if ($(window).scrollTop() <= 30) {
					$header.removeClass('active');
				}
			}
		}, 100);
	});
	
	// ============================================
	// 모바일 메뉴 열기/닫기 (햄버거 버튼 토글)
	// ============================================
	$mobileBtn.on('click', function() {
		if ($mobileMenu.hasClass('open')) {
			$mobileMenu.removeClass('open');
			$body.removeClass('act');
			$body.css('overflow', '');
			$header.removeClass('mobile-open');
		} else {
			$mobileMenu.addClass('open');
			$body.addClass('act');
			$body.css('overflow', 'hidden');
			$header.addClass('mobile-open active');
		}
		updateHeaderClass();
	});
	
	// ============================================
	// 모바일 서브메뉴 아코디언
	// ============================================
	$('.mobile-submenu-toggle').on('click', function(e) {
		e.preventDefault();
		var $parent = $(this).closest('.mobile-depth1');
		var $siblings = $parent.siblings('.mobile-depth1');
		
		// 현재 항목 토글
		$parent.toggleClass('open');
		
		// 다른 항목 닫기
		$siblings.removeClass('open');
	});
	
	// ============================================
	// 창 크기 변경 시 처리
	// ============================================
	$(window).on('resize', function() {
		// 데스크톱 크기로 변경되면 모바일 메뉴 닫기
		if ($(window).width() > 1024) {
			$mobileMenu.removeClass('open');
			$body.removeClass('act');
			$body.css('overflow', '');
			$header.removeClass('mobile-open');
			updateHeaderClass();
		}
	});
	
	// ============================================
	// 헤더 클래스 업데이트 함수
	// ============================================
	function updateHeaderClass() {
		if ($mobileMenu.hasClass('open')) {
			$header.addClass('active mobile-open');
		} else {
			$header.removeClass('mobile-open');
			// 스크롤 위치 확인
			if ($(window).scrollTop() <= 30 && !$header.is(':hover')) {
				$header.removeClass('active');
			}
		}
	}
	
	// ESC 키로 모바일 메뉴 닫기
	$(document).on('keydown', function(e) {
		if (e.key === 'Escape' && $mobileMenu.hasClass('open')) {
			$mobileMenu.removeClass('open');
			$body.removeClass('act');
			$body.css('overflow', '');
			$header.removeClass('mobile-open');
			updateHeaderClass();
		}
	});
});

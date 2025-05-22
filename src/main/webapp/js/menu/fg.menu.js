/*--------------------------------------------------------------------
Scripts for creating and manipulating custom myMenus based on standard <ul> markup
Version: 3.0, 03.31.2009

By: Maggie Costello Wachs (maggie@filamentgroup.com) and Scott Jehl (scott@filamentgroup.com)
	http://www.filamentgroup.com
	* reference articles: http://www.filamentgroup.com/lab/jquery_ipod_style_drilldown_myMenu/

Copyright (c) 2009 Filament Group
Dual licensed under the MIT (filamentgroup.com/examples/mit-license.txt) and GPL (filamentgroup.com/examples/gpl-license.txt) licenses.
--------------------------------------------------------------------*/


var allUImyMenus = [];
var anchoPadres = 180; //Tamanio por defecto del menu
var anchoHijos = 180; //Tamanio por defecto de las sublistas
$.fn.myMenu = function(options){
	var caller = this;
	var options = options;
	var m = new myMenu(caller, options);
	allUImyMenus.push(m);

	$(this)
	.mousedown(function(){
		if (!m.myMenuOpen) { m.showLoading(); };
	})
	.click(function(){
		if (m.myMenuOpen == false) { m.showmyMenu(); }
		else { m.kill(); };
		return false;
	});
};

function myMenu(caller, options){
	var myMenu = this;
	var caller = $(caller);
	var container = $('<div class="fg-myMenu-container ui-widget ui-widget-content ui-corner-all">'+options.content+'</div>');

	this.myMenuOpen = false;
	this.myMenuExists = false;

	var options = jQuery.extend({
		content: null,
		width: anchoPadres, // width of myMenu container, must be set or passed in to calculate widths of child myMenus
		maxHeight: anchoPadres, // max height of myMenu (if a drilldown: height does not include breadcrumb)
		positionOpts: {
			posX: 'left',
			posY: 'bottom',
			offsetX: 0,
			offsetY: 0,
			directionH: 'right',
			directionV: 'down',
			detectH: true, // do horizontal collision detection
			detectV: true, // do vertical collision detection
			linkToFront: false
		},
		showSpeed: 200, // show/hide speed in milliseconds
		callerOnState: 'ui-state-active', // class to change the appearance of the link/button when the myMenu is showing
		loadingState: 'ui-state-loading', // class added to the link/button while the myMenu is created
		linkHover: 'ui-state-hover', // class for myMenu option hover state
		linkHoverSecondary: 'li-hover', // alternate class, may be used for multi-level myMenus
                widthHijo : anchoHijos,
	// ----- multi-level myMenu defaults -----
		crossSpeed: 200, // cross-fade speed for multi-level myMenus
		crumbDefaultText: 'Choose an option:',
		backLink: true, // in the ipod-style myMenu: instead of breadcrumbs, show only a 'back' link
		backLinkText: 'Back',
		flyOut: false, // multi-level myMenus are ipod-style by default; this parameter overrides to make a flyout instead
		flyOutOnState: 'ui-state-default',
		nextmyMenuLink: 'ui-icon-triangle-1-e', // class to style the link (specifically, a span within the link) used in the multi-level myMenu to show the next level
		topLinkText: 'All',
		nextCrumbLink: 'ui-icon-carat-1-e'
	}, options);

	var killAllmyMenus = function(){
		$.each(allUImyMenus, function(i){
			if (allUImyMenus[i].myMenuOpen) { allUImyMenus[i].kill(); };
		});
	};

	this.kill = function(){
		caller
			.removeClass(options.loadingState)
			.removeClass('fg-myMenu-open')
			.removeClass(options.callerOnState);
		container.find('li').removeClass(options.linkHoverSecondary).find('a').removeClass(options.linkHover);
		if (options.flyOutOnState) { container.find('li a').removeClass(options.flyOutOnState); };
		if (options.callerOnState) { 	caller.removeClass(options.callerOnState); };
		if (container.is('.fg-myMenu-ipod')) { myMenu.resetDrilldownmyMenu(); };
		if (container.is('.fg-myMenu-flyout')) { myMenu.resetFlyoutmyMenu(); };
		container.parent().hide();
		myMenu.myMenuOpen = false;

		$(document).unbind('click', killAllmyMenus);
		$(document).unbind('keydown');
	};

	this.showLoading = function(){
		caller.addClass(options.loadingState);
	};

	this.showmyMenu = function(){
		killAllmyMenus();
		if (!myMenu.myMenuExists) { myMenu.create() };
		caller
			.addClass('fg-myMenu-open')
			.addClass(options.callerOnState);
		container.parent().show().click(function(){ myMenu.kill(); return false; });
		container.hide().slideDown(options.showSpeed).find('.fg-myMenu:eq(0)');
		myMenu.myMenuOpen = true;

		caller.removeClass(options.loadingState);
		$(document).click(killAllmyMenus);

		// assign key events
		$(document).keydown(function(event){
			var e;
			if (event.which  !="") { e = event.which; }
			else if (event.charCode  != "") { e = event.charCode; }
			else if (event.keyCode  != "") { e = event.keyCode; }

			var myMenuType = ($(event.target).parents('div').is('.fg-myMenu-flyout')) ? 'flyout' : 'ipod' ;

			switch(e) {
				case 37: // left arrow
					if (myMenuType == 'flyout') {
						$(event.target).trigger('mouseout');
						if ($('.'+options.flyOutOnState).size() > 0) { $('.'+options.flyOutOnState).trigger('mouseover'); };
					};

					if (myMenuType == 'ipod') {
						$(event.target).trigger('mouseout');
						if ($('.fg-myMenu-footer').find('a').size() > 0) { $('.fg-myMenu-footer').find('a').trigger('click'); };
						if ($('.fg-myMenu-header').find('a').size() > 0) { $('.fg-myMenu-current-crumb').prev().find('a').trigger('click'); };
						if ($('.fg-myMenu-current').prev().is('.fg-myMenu-indicator')) {
							$('.fg-myMenu-current').prev().trigger('mouseover');
						};
					};
					return false;
					break;

				case 38: // up arrow
					if ($(event.target).is('.' + options.linkHover)) {
						var prevLink = $(event.target).parent().prev().find('a:eq(0)');
						if (prevLink.size() > 0) {
							$(event.target).trigger('mouseout');
							prevLink.trigger('mouseover');
						};
					}
					else { container.find('a:eq(0)').trigger('mouseover'); }
					return false;
					break;

				case 39: // right arrow
					if ($(event.target).is('.fg-myMenu-indicator')) {
						if (myMenuType == 'flyout') {
							$(event.target).next().find('a:eq(0)').trigger('mouseover');
						}
						else if (myMenuType == 'ipod') {
							$(event.target).trigger('click');
							setTimeout(function(){
								$(event.target).next().find('a:eq(0)').trigger('mouseover');
							}, options.crossSpeed);
						};
					};
					return false;
					break;

				case 40: // down arrow
					if ($(event.target).is('.' + options.linkHover)) {
						var nextLink = $(event.target).parent().next().find('a:eq(0)');
						if (nextLink.size() > 0) {
							$(event.target).trigger('mouseout');
							nextLink.trigger('mouseover');
						};
					}
					else { container.find('a:eq(0)').trigger('mouseover'); }
					return false;
					break;

				case 27: // escape
					killAllmyMenus();
					break;

				case 13: // enter
					if ($(event.target).is('.fg-myMenu-indicator') && myMenuType == 'ipod') {
						$(event.target).trigger('click');
						setTimeout(function(){
							$(event.target).next().find('a:eq(0)').trigger('mouseover');
						}, options.crossSpeed);
					};
					break;
			};
		});
	};

	this.create = function(){
		container.css({ width: options.width }).appendTo('body').find('ul:first').not('.fg-myMenu-breadcrumb').addClass('fg-myMenu');
		container.find('ul, li a').addClass('ui-corner-all');

		// aria roles & attributes
		container.find('ul').attr('role', 'myMenu').eq(0).attr('aria-activedescendant','active-myMenuitem').attr('aria-labelledby', caller.attr('id'));
		container.find('li').attr('role', 'myMenuitem');
		container.find('li:has(ul)').attr('aria-haspopup', 'true').find('ul').attr('aria-expanded', 'false');
		container.find('a').attr('tabindex', '-1');

		// when there are multiple levels of hierarchy, create flyout or drilldown myMenu
		if (container.find('ul').size() > 1) {
			if (options.flyOut) { myMenu.flyout(container, options); }
			else { myMenu.drilldown(container, options); }
		}
		else {
			container.find('a').click(function(){
				myMenu.chooseItem(this);
				return false;
			});
		};

		if (options.linkHover) {
			var allLinks = container.find('.fg-myMenu li a');
			allLinks.hover(
				function(){
					var myMenuitem = $(this);
					$('.'+options.linkHover).removeClass(options.linkHover).blur().parent().removeAttr('id');
					$(this).addClass(options.linkHover).focus().parent().attr('id','active-myMenuitem');
				},
				function(){
					$(this).removeClass(options.linkHover).blur().parent().removeAttr('id');
				}
			);
		};

		if (options.linkHoverSecondary) {
			container.find('.fg-myMenu li').hover(
				function(){
					$(this).siblings('li').removeClass(options.linkHoverSecondary);
					if (options.flyOutOnState) { $(this).siblings('li').find('a').removeClass(options.flyOutOnState); }
					$(this).addClass(options.linkHoverSecondary);
				},
				function(){ $(this).removeClass(options.linkHoverSecondary); }
			);
		};

		myMenu.setPosition(container, caller, options);
		myMenu.myMenuExists = true;

	};

	this.chooseItem = function(item){
		myMenu.kill();
		// edit this for your own custom function/callback:
		$('#myMenuSelection').text($(item).text());
		// location.href = $(item).attr('href');
	};
};

myMenu.prototype.flyout = function(container, options) {
	var myMenu = this;

	this.resetFlyoutmyMenu = function(){
		var allLists = container.find('ul ul');
		allLists.removeClass('ui-widget-content').hide();
	};

	container.addClass('fg-myMenu-flyout').find('li:has(ul)').each(function(){
                var linkWidth = $(this).parent().width();
		var showTimer, hideTimer;
		var allSubLists = $(this).find('ul');
		
                $.each(allSubLists,function(indice,valor){
                    $(valor).css({ left: linkWidth, width: options.widthHijo }).hide();                    
                });

		$(this).find('a:eq(0)').addClass('fg-myMenu-indicator').html('<span style="width:90%;">' + $(this).find('a:eq(0)').html() + '</span><span class="ui-icon '+options.nextmyMenuLink+'"></span>').hover(
			function(){
				clearTimeout(hideTimer);
				var subList = $(this).next();
				if (!fitVertical(subList, $(this).offset().top)) { subList.css({ top: 'auto', bottom: 0 }); };
				if (!fitHorizontal(subList, $(this).offset().left + 100)) { subList.css({ left: 'auto', right: linkWidth, 'z-index': 999 }); };
				showTimer = setTimeout(function(){
					subList.addClass('ui-widget-content').show(options.showSpeed).attr('aria-expanded', 'true');
				}, 300);
			},
			function(){
				clearTimeout(showTimer);
				var subList = $(this).next();
				hideTimer = setTimeout(function(){
					subList.removeClass('ui-widget-content').hide(options.showSpeed).attr('aria-expanded', 'false');
				}, 400);
			}
		);

		$(this).find('ul a').hover(
			function(){
				clearTimeout(hideTimer);
				if ($(this).parents('ul').prev().is('a.fg-myMenu-indicator')) {
					$(this).parents('ul').prev().addClass(options.flyOutOnState);
				}
			},
			function(){
				hideTimer = setTimeout(function(){
					allSubLists.hide(options.showSpeed);
					container.find(options.flyOutOnState).removeClass(options.flyOutOnState);
				}, 500);
			}
		);
	});

	container.find('a').click(function(){
		myMenu.chooseItem(this);
		return false;
	});
};


myMenu.prototype.drilldown = function(container, options) {
	var myMenu = this;
	var topList = container.find('.fg-myMenu');
	var breadcrumb = $('<ul class="fg-myMenu-breadcrumb ui-widget-header ui-corner-all ui-helper-clearfix"></ul>');
	var crumbDefaultHeader = $('<li class="fg-myMenu-breadcrumb-text">'+options.crumbDefaultText+'</li>');
	var firstCrumbText = (options.backLink) ? options.backLinkText : options.topLinkText;
	var firstCrumbClass = (options.backLink) ? 'fg-myMenu-prev-list' : 'fg-myMenu-all-lists';
	var firstCrumbLinkClass = (options.backLink) ? 'ui-state-default ui-corner-all' : '';
	var firstCrumbIcon = (options.backLink) ? '<span class="ui-icon ui-icon-triangle-1-w"></span>' : '';
	var firstCrumb = $('<li class="'+firstCrumbClass+'"><a href="#" class="'+firstCrumbLinkClass+'">'+firstCrumbIcon+firstCrumbText+'</a></li>');

	container.addClass('fg-myMenu-ipod');

	if (options.backLink) { breadcrumb.addClass('fg-myMenu-footer').appendTo(container).hide(); }
	else { breadcrumb.addClass('fg-myMenu-header').prependTo(container); };
	breadcrumb.append(crumbDefaultHeader);

	var checkmyMenuHeight = function(el){
		if (el.height() > options.maxHeight) { el.addClass('fg-myMenu-scroll') };
		el.css({ height: options.maxHeight });
	};

	var resetChildmyMenu = function(el){ el.removeClass('fg-myMenu-scroll').removeClass('fg-myMenu-current').height('auto'); };

	this.resetDrilldownmyMenu = function(){
		$('.fg-myMenu-current').removeClass('fg-myMenu-current');
		topList.animate({ left: 0 }, options.crossSpeed, function(){
			$(this).find('ul').each(function(){
				$(this).hide();
				resetChildmyMenu($(this));
			});
			topList.addClass('fg-myMenu-current');
		});
		$('.fg-myMenu-all-lists').find('span').remove();
		breadcrumb.empty().append(crumbDefaultHeader);
		$('.fg-myMenu-footer').empty().hide();
		checkmyMenuHeight(topList);
	};

	topList
		.addClass('fg-myMenu-content fg-myMenu-current ui-widget-content ui-helper-clearfix')
		.css({ width: container.width() })
		.find('ul')
			.css({ width: container.width(), left: container.width() })
			.addClass('ui-widget-content')
			.hide();
	checkmyMenuHeight(topList);

	topList.find('a').each(function(){
		// if the link opens a child myMenu:
		if ($(this).next().is('ul')) {
			$(this)
				.addClass('fg-myMenu-indicator')
				.each(function(){ $(this).html('<span>' + $(this).text() + '</span><span class="ui-icon '+options.nextmyMenuLink+'"></span>'); })
				.click(function(){ // ----- show the next myMenu
					var nextList = $(this).next();
		    		var parentUl = $(this).parents('ul:eq(0)');
		    		var parentLeft = (parentUl.is('.fg-myMenu-content')) ? 0 : parseFloat(topList.css('left'));
		    		var nextLeftVal = Math.round(parentLeft - parseFloat(container.width()));
		    		var footer = $('.fg-myMenu-footer');

		    		// show next myMenu

		    		resetChildmyMenu(parentUl);
		    		checkmyMenuHeight(nextList);
					topList.animate({ left: nextLeftVal }, options.crossSpeed);
		    		nextList.show().addClass('fg-myMenu-current').attr('aria-expanded', 'true');

		    		var setPrevmyMenu = function(backlink){
		    			var b = backlink;
		    			var c = $('.fg-myMenu-current');
			    		var prevList = c.parents('ul:eq(0)');
			    		c.hide().attr('aria-expanded', 'false');
		    			resetChildmyMenu(c);
		    			checkmyMenuHeight(prevList);
			    		prevList.addClass('fg-myMenu-current').attr('aria-expanded', 'true');
			    		if (prevList.hasClass('fg-myMenu-content')) { b.remove(); footer.hide(); };
		    		};

					// initialize "back" link
					if (options.backLink) {
						if (footer.find('a').size() == 0) {
							footer.show();
							$('<a href="#"><span class="ui-icon ui-icon-triangle-1-w"></span> <span>Back</span></a>')
								.appendTo(footer)
								.click(function(){ // ----- show the previous myMenu
									var b = $(this);
						    		var prevLeftVal = parseFloat(topList.css('left')) + container.width();
						    		topList.animate({ left: prevLeftVal },  options.crossSpeed, function(){
						    			setPrevmyMenu(b);
						    		});
									return false;
								});
						}
					}
					// or initialize top breadcrumb
		    		else {
		    			if (breadcrumb.find('li').size() == 1){
							breadcrumb.empty().append(firstCrumb);
							firstCrumb.find('a').click(function(){
								myMenu.resetDrilldownmyMenu();
								return false;
							});
						}
						$('.fg-myMenu-current-crumb').removeClass('fg-myMenu-current-crumb');
						var crumbText = $(this).find('span:eq(0)').text();
						var newCrumb = $('<li class="fg-myMenu-current-crumb"><a href="javascript://" class="fg-myMenu-crumb">'+crumbText+'</a></li>');
						newCrumb
							.appendTo(breadcrumb)
							.find('a').click(function(){
								if ($(this).parent().is('.fg-myMenu-current-crumb')){
									myMenu.chooseItem(this);
								}
								else {
									var newLeftVal = - ($('.fg-myMenu-current').parents('ul').size() - 1) * anchoPadres;
									topList.animate({ left: newLeftVal }, options.crossSpeed, function(){
										setPrevmyMenu();
									});

									// make this the current crumb, delete all breadcrumbs after this one, and navigate to the relevant myMenu
									$(this).parent().addClass('fg-myMenu-current-crumb').find('span').remove();
									$(this).parent().nextAll().remove();
								};
								return false;
							});
						newCrumb.prev().append(' <span class="ui-icon '+options.nextCrumbLink+'"></span>');
		    		};
		    		return false;
    			});
		}
		// if the link is a leaf node (doesn't open a child myMenu)
		else {
			$(this).click(function(){
				myMenu.chooseItem(this);
				return false;
			});
		};
	});
};


/* myMenu.prototype.setPosition parameters (defaults noted with *):
	referrer = the link (or other element) used to show the overlaid object
	settings = can override the defaults:
		- posX/Y: where the top left corner of the object should be positioned in relation to its referrer.
				X: left*, center, right
				Y: top, center, bottom*
		- offsetX/Y: the number of pixels to be offset from the x or y position.  Can be a positive or negative number.
		- directionH/V: where the entire myMenu should appear in relation to its referrer.
				Horizontal: left*, right
				Vertical: up, down*
		- detectH/V: detect the viewport horizontally / vertically
		- linkToFront: copy the myMenu link and place it on top of the myMenu (visual effect to make it look like it overlaps the object) */

myMenu.prototype.setPosition = function(widget, caller, options) {
	var el = widget;
	var referrer = caller;
	var dims = {
		refX: referrer.offset().left,
		refY: referrer.offset().top,
		refW: referrer.getTotalWidth(),
		refH: referrer.getTotalHeight()
	};
	var options = options;
	var xVal, yVal;

	var helper = $('<div class="positionHelper"></div>');
	helper.css({ position: 'absolute', left: dims.refX, top: dims.refY, width: dims.refW, height: dims.refH });
	el.wrap(helper);

	// get X pos
	switch(options.positionOpts.posX) {
		case 'left': 	xVal = 0;
			break;
		case 'center': xVal = dims.refW / 2;
			break;
		case 'right': xVal = dims.refW;
			break;
	};

	// get Y pos
	switch(options.positionOpts.posY) {
		case 'top': 	yVal = 0;
			break;
		case 'center': yVal = dims.refH / 2;
			break;
		case 'bottom': yVal = dims.refH;
			break;
	};

	// add the offsets (zero by default)
	xVal += options.positionOpts.offsetX;
	yVal += options.positionOpts.offsetY;

	// position the object vertically
	if (options.positionOpts.directionV == 'up') {
		el.css({ top: 'auto', bottom: yVal });
		if (options.positionOpts.detectV && !fitVertical(el)) {
			el.css({ bottom: 'auto', top: yVal });
		}
	}
	else {
		el.css({ bottom: 'auto', top: yVal });
		if (options.positionOpts.detectV && !fitVertical(el)) {
			el.css({ top: 'auto', bottom: yVal });
		}
	};

	// and horizontally
	if (options.positionOpts.directionH == 'left') {
		el.css({ left: 'auto', right: xVal });
		if (options.positionOpts.detectH && !fitHorizontal(el)) {
			el.css({ right: 'auto', left: xVal });
		}
	}
	else {
		el.css({ right: 'auto', left: xVal });
		if (options.positionOpts.detectH && !fitHorizontal(el)) {
			el.css({ left: 'auto', right: xVal });
		}
	};

	// if specified, clone the referring element and position it so that it appears on top of the myMenu
	if (options.positionOpts.linkToFront) {
		referrer.clone().addClass('linkClone').css({
			position: 'absolute',
			top: 0,
			right: 'auto',
			bottom: 'auto',
			left: 0,
			width: referrer.width(),
			height: referrer.height()
		}).insertAfter(el);
	};
};


/* Utilities to sort and find viewport dimensions */

function sortBigToSmall(a, b) { return b - a; };

jQuery.fn.getTotalWidth = function(){
	return $(this).width() + parseInt($(this).css('paddingRight')) + parseInt($(this).css('paddingLeft')) + parseInt($(this).css('borderRightWidth')) + parseInt($(this).css('borderLeftWidth'));
};

jQuery.fn.getTotalHeight = function(){
	return $(this).height() + parseInt($(this).css('paddingTop')) + parseInt($(this).css('paddingBottom')) + parseInt($(this).css('borderTopWidth')) + parseInt($(this).css('borderBottomWidth'));
};

function getScrollTop(){
	return self.pageYOffset || document.documentElement.scrollTop || document.body.scrollTop;
};

function getScrollLeft(){
	return self.pageXOffset || document.documentElement.scrollLeft || document.body.scrollLeft;
};

function getWindowHeight(){
	var de = document.documentElement;
	return self.innerHeight || (de && de.clientHeight) || document.body.clientHeight;
};

function getWindowWidth(){
	var de = document.documentElement;
	return self.innerWidth || (de && de.clientWidth) || document.body.clientWidth;
};

/* Utilities to test whether an element will fit in the viewport
	Parameters:
	el = element to position, required
	leftOffset / topOffset = optional parameter if the offset cannot be calculated (i.e., if the object is in the DOM but is set to display: 'none') */

function fitHorizontal(el, leftOffset){
	var leftVal = parseInt(leftOffset) || $(el).offset().left;
	return (leftVal + $(el).width() <= getWindowWidth() + getScrollLeft() && leftVal - getScrollLeft() >= 0);
};

function fitVertical(el, topOffset){
	var topVal = parseInt(topOffset) || $(el).offset().top;
	return (topVal + $(el).height() <= getWindowHeight() + getScrollTop() && topVal - getScrollTop() >= 0);
};

/*--------------------------------------------------------------------
 * javascript method: "pxToEm"
 * by:
   Scott Jehl (scott@filamentgroup.com)
   Maggie Wachs (maggie@filamentgroup.com)
   http://www.filamentgroup.com
 *
 * Copyright (c) 2008 Filament Group
 * Dual licensed under the MIT (filamentgroup.com/examples/mit-license.txt) and GPL (filamentgroup.com/examples/gpl-license.txt) licenses.
 *
 * Description: Extends the native Number and String objects with pxToEm method. pxToEm converts a pixel value to ems depending on inherited font size.
 * Article: http://www.filamentgroup.com/lab/retaining_scalable_interfaces_with_pixel_to_em_conversion/
 * Demo: http://www.filamentgroup.com/examples/pxToEm/
 *
 * Options:
 		scope: string or jQuery selector for font-size scoping
 		reverse: Boolean, true reverses the conversion to em-px
 * Dependencies: jQuery library
 * Usage Example: myPixelValue.pxToEm(); or myPixelValue.pxToEm({'scope':'#navigation', reverse: true});
 *
 * Version: 2.0, 08.01.2008
 * Changelog:
 *		08.02.2007 initial Version 1.0
 *		08.01.2008 - fixed font-size calculation for IE
--------------------------------------------------------------------*/

Number.prototype.pxToEm = String.prototype.pxToEm = function(settings){
	//set defaults
	settings = jQuery.extend({
		scope: 'body',
		reverse: false
	}, settings);

	var pxVal = (this == '') ? 0 : parseFloat(this);
	var scopeVal;
	var getWindowWidth = function(){
		var de = document.documentElement;
		return self.innerWidth || (de && de.clientWidth) || document.body.clientWidth;
	};

	/* When a percentage-based font-size is set on the body, IE returns that percent of the window width as the font-size.
		For example, if the body font-size is 62.5% and the window width is 1000px, IE will return 625px as the font-size.
		When this happens, we calculate the correct body font-size (%) and multiply it by 16 (the standard browser font size)
		to get an accurate em value. */

	if (settings.scope == 'body' && $.browser.msie && (parseFloat($('body').css('font-size')) / getWindowWidth()).toFixed(1) > 0.0) {
		var calcFontSize = function(){
			return (parseFloat($('body').css('font-size'))/getWindowWidth()).toFixed(3) * 16;
		};
		scopeVal = calcFontSize();
	}
	else { scopeVal = parseFloat(jQuery(settings.scope).css("font-size")); };

	var result = (settings.reverse == true) ? (pxVal * scopeVal).toFixed(2) + 'px' : (pxVal / scopeVal).toFixed(2) + 'em';
	return result;
};
-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('优惠券基表', '2000', '1', 'coupon', 'coupon/coupon/index', 1, 0, 'C', '0', '0', 'coupon:coupon:list', '#', 'admin', sysdate(), '', null, '优惠券基表菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('优惠券基表查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'coupon:coupon:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('优惠券基表新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'coupon:coupon:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('优惠券基表修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'coupon:coupon:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('优惠券基表删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'coupon:coupon:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('优惠券基表导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'coupon:coupon:export',       '#', 'admin', sysdate(), '', null, '');
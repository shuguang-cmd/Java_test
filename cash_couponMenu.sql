-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('现金卷表', '2000', '1', 'cash_coupon', 'cash_coupon/cash_coupon/index', 1, 0, 'C', '0', '0', 'cash_coupon:cash_coupon:list', '#', 'admin', sysdate(), '', null, '现金卷表菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('现金卷表查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'cash_coupon:cash_coupon:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('现金卷表新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'cash_coupon:cash_coupon:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('现金卷表修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'cash_coupon:cash_coupon:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('现金卷表删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'cash_coupon:cash_coupon:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('现金卷表导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'cash_coupon:cash_coupon:export',       '#', 'admin', sysdate(), '', null, '');
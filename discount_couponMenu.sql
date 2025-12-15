-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('折扣表', '2000', '1', 'discount_coupon', 'discount_coupon/discount_coupon/index', 1, 0, 'C', '0', '0', 'discount_coupon:discount_coupon:list', '#', 'admin', sysdate(), '', null, '折扣表菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('折扣表查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'discount_coupon:discount_coupon:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('折扣表新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'discount_coupon:discount_coupon:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('折扣表修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'discount_coupon:discount_coupon:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('折扣表删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'discount_coupon:discount_coupon:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('折扣表导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'discount_coupon:discount_coupon:export',       '#', 'admin', sysdate(), '', null, '');